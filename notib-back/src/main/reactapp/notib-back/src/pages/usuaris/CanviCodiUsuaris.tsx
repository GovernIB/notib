import React from 'react';
import { useTranslation } from 'react-i18next';
import { useNavigate } from 'react-router-dom';
import {
    Box,
    Button,
    Chip,
    CircularProgress,
    DialogContentText,
    Grid,
    Icon,
    TextField,
    Typography,
} from '@mui/material';
import { DialogButton, GridPage, useMuiContentDialog, useResourceApiService } from 'reactlib';
import PageTitle from '../../components/PageTitle.tsx';
import ScreenFrame from '../../components/ScreenFrame.tsx';
import { icons } from '../../utils/icons.ts';

type EstatLinia = 'pendent' | 'processant' | 'ok' | 'error' | 'cancelat';

interface LiniaResultat {
    /** Línia original del textarea. */
    linea: string;
    codiAntic?: string;
    codiNou?: string;
    estat: EstatLinia;
    /** Clau i18n del missatge de resultat (errors de validació del backend). */
    missatgeKey?: string;
    /** Missatge lliure (errors d'excepció del backend), si no hi ha clau. */
    missatge?: string;
    registresModificats?: number;
    duracio?: number;
}

const ACTION_CANVI_CODI = 'CANVI_CODI_USUARI';

/** Format `codiAntic=codiNou` sense espais, com el missatge d'error llegat. */
const FORMAT_LINIA = /^([^=\s]+)=([^=\s]+)$/;

export const CanviCodiUsuaris = () => {
    const { t } = useTranslation();
    const navigate = useNavigate();
    const { isReady: apiIsReady, artifactAction } = useResourceApiService('usuariResource');
    const [dialogShow, dialogComponent] = useMuiContentDialog();

    const [codis, setCodis] = React.useState('');
    const [resultats, setResultats] = React.useState<LiniaResultat[]>([]);
    const [processant, setProcessant] = React.useState(false);

    const actualitzaLinia = (index: number, patch: Partial<LiniaResultat>) => {
        setResultats((prev) => prev.map((r, i) => (i === index ? { ...r, ...patch } : r)));
    };

    const executaCanviCodi = (codiAntic: string, codiNou: string, confirmarSiNouExisteix: boolean) =>
        artifactAction(undefined, {
            code: ACTION_CANVI_CODI,
            data: { codiAntic, codiNou, confirmarSiNouExisteix },
        });

    /** Traducció de les respostes de validació del backend (flags de la resposta). */
    const missatgeError = (resposta: any): string =>
        resposta?.usuariActual
            ? t('page.usuaris.canviCodi.anticEsActual')
            : !resposta?.usuariAnticExists
                ? t('page.usuaris.canviCodi.anticNotFound')
                : (resposta?.error ?? t('page.usuaris.canviCodi.formatError'));

    /** Equivaleix a confirmAction() del JSP: atura el bucle fins que l'usuari decideix. */
    const demanaConfirmacio = async (codiAntic: string, codiNou: string): Promise<boolean> => {
        const botons: DialogButton[] = [
            {
                value: 'cancelar',
                text: t('page.usuaris.canviCodi.botoCancelar'),
                componentProps: { variant: 'outlined' },
            },
            {
                value: 'continuar',
                text: t('page.usuaris.canviCodi.botoContinuar'),
                icon: 'check',
                componentProps: { variant: 'contained' },
            },
        ];
        const resposta = await dialogShow(
            t('page.usuaris.canviCodi.nouExists', { antic: codiAntic, nou: codiNou }),
            <DialogContentText>{t('page.usuaris.canviCodi.nouExistsDetall')}</DialogContentText>,
            botons,
            { maxWidth: 'sm', fullWidth: true },
            true // modal: cal triar explícitament continuar o cancel·lar, com al JSP
        ).catch(() => null);
        return resposta === 'continuar';
    };

    const processCodis = async () => {
        // Estat inicial: una fila per línia no buida; les de format incorrecte ja queden en error.
        const inicials: LiniaResultat[] = codis
            .split('\n')
            .map((linea) => linea.trim())
            .filter((linea) => linea !== '')
            .map((linea) => {
                const match = FORMAT_LINIA.exec(linea);
                return match
                    ? { linea, codiAntic: match[1], codiNou: match[2], estat: 'pendent' as EstatLinia }
                    : {
                        linea,
                        estat: 'error' as EstatLinia,
                        missatgeKey: 'page.usuaris.canviCodi.formatError',
                    };
            });
        setResultats(inicials);
        setProcessant(true);

        try {
            // Seqüencial com processNextLine del JSP: cada canvi depèn dels anteriors
            // i volem progrés i duració per línia.
            for (let i = 0; i < inicials.length; i++) {
                const { codiAntic, codiNou } = inicials[i];
                if (!codiAntic || !codiNou) {
                    continue; // format incorrecte, ja marcat
                }
                actualitzaLinia(i, { estat: 'processant' });
                try {
                    let resposta = await executaCanviCodi(codiAntic, codiNou, false);

                    if (!resposta?.ok && resposta?.usuariNouExists && resposta?.usuariAnticExists && !resposta?.usuariActual) {
                        const confirmar = await demanaConfirmacio(codiAntic, codiNou);
                        if (!confirmar) {
                            actualitzaLinia(i, {
                                estat: 'cancelat',
                                missatgeKey: 'page.usuaris.canviCodi.canviCancelat',
                            });
                            continue;
                        }
                        resposta = await executaCanviCodi(codiAntic, codiNou, true);
                    }

                    if (resposta?.ok) {
                        actualitzaLinia(i, {
                            estat: 'ok',
                            registresModificats: resposta.registresModificats,
                            duracio: resposta.duracio,
                        });
                    } else {
                        actualitzaLinia(i, { estat: 'error', missatge: missatgeError(resposta) });
                    }
                } catch (error: any) {
                    actualitzaLinia(i, {
                        estat: 'error',
                        missatge: error?.message ?? t('page.usuaris.canviCodi.formatError'),
                    });
                }
            }
        } finally {
            setProcessant(false);
        }
    };

    const iconaResultat = (linia: LiniaResultat) => {
        switch (linia.estat) {
            case 'ok':
                return <Icon sx={{ color: 'success.main' }}>check_circle</Icon>;
            case 'error':
                return <Icon sx={{ color: 'error.main' }}>cancel</Icon>;
            case 'cancelat':
                return <Icon sx={{ color: 'warning.main' }}>cancel</Icon>;
            case 'processant':
                return <CircularProgress size={20} />;
            default:
                return <Icon sx={{ color: 'text.disabled' }}>hourglass_empty</Icon>;
        }
    };

    const textLinia = (linia: LiniaResultat) =>
        linia.codiAntic && linia.codiNou
            ? t('page.usuaris.canviCodi.processant', { antic: linia.codiAntic, nou: linia.codiNou })
            : linia.linea;

    const textResultat = (linia: LiniaResultat) => {
        if (linia.missatgeKey) {
            return t(linia.missatgeKey);
        }
        if (linia.estat === 'ok' && linia.registresModificats != null) {
            return t('page.usuaris.canviCodi.processats', { count: linia.registresModificats });
        }
        return linia.missatge ?? '';
    };

    const colorResultat = (linia: LiniaResultat) =>
        linia.estat === 'ok'
            ? 'success.main'
            : linia.estat === 'cancelat'
                ? 'warning.main'
                : linhaOrError(linia);

    const linhaOrError = (linia: LiniaResultat) => (linia.estat === 'error' ? 'error.main' : 'text.primary');

    return (
        <>
            <PageTitle title={t('app.menu.canviCodiUsuaris')} />
            <GridPage>
                <ScreenFrame icon={icons.canviCodiUsuaris} title={t('app.menu.canviCodiUsuaris')}>
                    <Grid container spacing={2}>
                        <Grid size={12}>
                            <TextField
                                label={t('page.usuaris.canviCodi.mapeig')}
                                value={codis}
                                onChange={(e) => setCodis(e.target.value)}
                                multiline
                                rows={6}
                                fullWidth
                                disabled={processant}
                                helperText={t('page.usuaris.canviCodi.mapeigComentari')}
                            />
                        </Grid>

                        {resultats.map((linia, i) => (
                            <Grid key={i} size={12}>
                                <Box sx={{ display: 'flex', alignItems: 'center', gap: 1, flexWrap: 'wrap' }}>
                                    <Typography>{textLinia(linia)}</Typography>
                                    {iconaResultat(linia)}
                                    {linia.duracio != null && (
                                        <Chip label={`${linia.duracio} ms`} size="small" variant="outlined" />
                                    )}
                                    <Typography sx={{ color: colorResultat(linia) }}>
                                        {textResultat(linia)}
                                    </Typography>
                                </Box>
                            </Grid>
                        ))}

                        <Grid size={12}>
                            <Box sx={{ display: 'flex', justifyContent: 'flex-end', gap: 1 }}>
                                <Button
                                    variant="outlined"
                                    startIcon={<Icon>close</Icon>}
                                    disabled={processant}
                                    onClick={() => navigate('/')}
                                >
                                    {t('page.usuaris.canviCodi.botoTancar')}
                                </Button>
                                <Button
                                    variant="contained"
                                    color="success"
                                    startIcon={<Icon>save</Icon>}
                                    disabled={!apiIsReady || processant || codis.trim() === ''}
                                    onClick={processCodis}
                                >
                                    {t('page.usuaris.canviCodi.botoModifica')}
                                </Button>
                            </Box>
                        </Grid>
                    </Grid>
                    {dialogComponent}
                </ScreenFrame>
            </GridPage>
        </>
    );
};

export default CanviCodiUsuaris;
