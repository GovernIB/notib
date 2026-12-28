import React, {useState} from 'react';
import { useParams, useLocation } from 'react-router-dom';
import { useTranslation } from 'react-i18next';
import Grid from '@mui/material/Grid';
import Badge from '@mui/material/Badge';
import Typography from '@mui/material/Typography';
import Paper from '@mui/material/Paper';
import Box from '@mui/material/Box';
import {
    FormField,
    FormPage,
    MuiForm,
    useFormContext,
    useResourceApiService,
} from 'reactlib';
import EntitatFormTabTipusDocs from './EntitatFormTabTipusDocs';
import EntitatFormTabAplicacions from './EntitatFormTabAplicacions';
import EntitatFormTabPermisos from './EntitatFormTabPermisos';
import { useNotibContext } from '../../components/NotibContext';
import GridFormField, {FileFormField} from '../../components/GridFormField';
import { useTabParam } from '../../hooks/useSearchParams';
import { FormTabs, FormTabContent } from '../../components/FormTabs';
import Button from "@mui/material/Button";
import {Icon, Tooltip} from "@mui/material";
import PageTitle from "../../components/PageTitle.tsx";
import ScreenFrame from '../../components/ScreenFrame';
import { icons } from '../../utils/icons';
import FormScreen from "../../components/FormScreen.tsx";
import FormBackButton from "../../components/FormBackButton.tsx";
import { FORM_NO_TITLE } from "../../utils/formScreenTitle";

const useEntitatId = () => {

    const { id: paramId } = useParams();
    const location = useLocation();
    const { isReady, currentEntitatId } = useNotibContext();
    const isCurrentPathname = location.pathname.endsWith('current');
    const id = isCurrentPathname ? currentEntitatId : paramId != null ? parseInt(paramId) : paramId;
    return {isReady: isCurrentPathname ? isReady : true, id, hiddenBackButton: isCurrentPathname,
    };
};

// const CustomToolbar: React.FC = () => {
//
//     const theme = useTheme();
//     const { id, data } = useFormContext();
//     const { isReady: apiIsReady, fieldDownload: apiFieldDownload } = useResourceApiService('entitatResource');
//     const { getTokenParsed } = useAuthContext();
//     const [logoUrl, setLogoUrl] = React.useState<string>();
//     const [tokenParsed, setTokenParsed] = React.useState<any>();
//     const dataIsReady = data != null;
//     const backgroundColor = data?.colorFons ?? '#fff';
//     React.useEffect(() => setTokenParsed(getTokenParsed()), []);
//     React.useEffect(() => {
//
//         if (!apiIsReady || !dataIsReady) {
//             return;
//         }
//         if (!data.logoCapsalera) {
//             setLogoUrl(goibLogoLight);
//             return;
//         }
//         const args = { fieldName: 'logoCapsalera' };
//         apiFieldDownload(id, args).then((blobFileName) => setLogoUrl(URL.createObjectURL(blobFileName.blob)));
//
//     }, [apiIsReady, dataIsReady]);
//
//     React.useEffect(() => {
//             setLogoUrl(data.logoCapsalera ? `data:image/png;base64,${data.logoCapsalera.content}` : goibLogoLight);
//     }, [data?.logoCapsalera]);
//
//     return (
//         <Toolbar component={Paper} square sx={{ backgroundColor: backgroundColor }}>
//             {logoUrl && (<img alt="logo" src={logoUrl} height={49} style={{paddingLeft: '8px', paddingRight: '29px', borderRight: '1px solid ' + theme.palette.divider}}/>)}
//             <img alt="logo2" src={notibLogoLight} height={49} style={{ paddingLeft: '24px', verticalAlign: 'middle' }}/>
//             <div style={{ flexGrow: 1 }} />
//             {tokenParsed && <TextAvatar text={tokenParsed.name} />}
//         </Toolbar>
//     );
// };

const EntitatFormTabPersonalitzar: React.FC = () => {

    const { t } = useTranslation();
    const maxSize = 500 * 1024;
    return (
        <Paper variant="outlined" sx={{ p: 2, pt: 1 }}>
            <Typography variant="h6" gutterBottom>{t('page.entitats.form.personalitzar.capsalera')}</Typography>
            <Grid container spacing={2} sx={{ mt: 2 }}>
                <Grid size={12}>
                    <Typography sx={{ borderBottom: '1px solid gray', mt: 2, mb: 1 }}>{t('page.entitats.form.personalitzar.temaClar')}</Typography>
                </Grid>
                <FileFormField name={'logoImgFile'} maxSize={maxSize} />
                <FileFormField name={'faviconImgFile'} maxSize={maxSize} />
                <GridFormField name={'capsaleraColorFons'} type={'color'} size={6} />
                <GridFormField name={'capsaleraColorLletra'} type={'color'} size={6}/>

                <Grid size={12}>
                    <Typography sx={{ borderBottom: '1px solid gray', mt: 2, mb: 1 }}>{t('page.entitats.form.personalitzar.temaFosc')}</Typography>
                </Grid>
                <FileFormField name={'blackLogoImgFile'} maxSize={maxSize} />
                <FileFormField name={'blackFaviconImgFile'} maxSize={maxSize} />
                <GridFormField name={'blackCapsaleraColorFons'} type={'color'} size={6}/>
                <GridFormField name={'blackCapsaleraColorLletra'} type={'color'} size={6}/>
            </Grid>
        </Paper>
    );
};

const EntitatFormTabDades: React.FC = () => {

    const { data, apiRef } = useFormContext();
    const { t } = useTranslation();
    const { artifactAction: apiAction } = useResourceApiService('entitatResource');

    const dir3Changed = (codiDir3: string) => {

        if (!data.llibreEntitat) {
            return;
        }
        if (!codiDir3) {
            apiRef.current?.setFieldValue('llibreNom', '');
        }
        getLlibreEntitat(codiDir3);
    }

    const actualitzarLlibre = (codiDir3: string) => {

       if (data.llibreEntitat || !data.dir3Codi) {
            apiRef.current?.setFieldValue('llibreNom', '');
            return;
        }
        getLlibreEntitat(codiDir3);
    }

    const getLlibreEntitat = (codiDir3: string) => {

        apiAction(undefined, { code: 'LLIBRE_ENTITAT', data: {codiDir3: codiDir3} }).then(llibre => {
        if (!llibre) {
            return;
        }
        apiRef.current?.setFieldValue('llibre', llibre.codi);
        apiRef.current?.setFieldValue('llibreNom', llibre.nomCurt);

        }).catch(error => console.error(error))
    };
    //
    // const getOficinesEntitat = (oficinaEntitat: boolean, codiDir3: string) => {
    //
    //     if (!oficinaEntitat || ! codiDir3) {
    //         return;
    //     }
    //     apiAction(undefined, { code: 'OFICINES_ENTITAT', data: {codiDir3: codiDir3} }).then(oficines => {
    //         console.log(oficines);
    //         if (!oficines) {
    //             return;
    //         }
    //         console.log(oficines)
    //         apiRef.current?.setFieldValue('oficina', oficines);
    //         // apiRef.current?.setFieldValue('nomOficinaVirtual', oficina.nomCurt);
    //
    //     }).catch(error => console.error(error))
    // };

    const [oficines, setOficines] = useState<any[]>([]);

    const oficinaOptions = oficines.map((oficina) => ({
        value: oficina.codi,
        description: oficina.nom,
    }));

    const getOficinesEntitat = async (oficinaEntitat: boolean, codiDir3: string) => {

        if (!oficinaEntitat || !codiDir3) {
            setOficines([]);
            apiRef.current?.setFieldValue("oficina", undefined);
            return;
        }

        try {
            const result = await apiAction(undefined, {code: "OFICINES_ENTITAT", data: {codiDir3,},});
            const oficinaList = result.oficines ?? [];
            setOficines(oficinaList);
            // Clear the selected value when the list changes
            apiRef.current?.setFieldValue("oficina", undefined);
        } catch (error) {
            console.error(error);
            setOficines([]);
        }
    };

    return (
        <Grid container spacing={2}>
            <GridFormField size={4} name="codi" />
            <GridFormField size={4} name="tipus" />
            <GridFormField size={8} name="nom" />
            <Grid size={4} />
            <GridFormField size={4} name="dir3Codi" onChange={dir3Codi => dir3Changed(dir3Codi)} />
            <GridFormField size={4} name="dir3CodiReg" />
            <Grid size={4} />
            <GridFormField size={12} name="apiKey" />
            <GridFormField size={6} name="activa" typeSwitch />
            <GridFormField size={6} name="ambEntregaDeh" typeSwitch />
            <GridFormField size={6} name="entregaCieActiva" typeSwitch />
            {data?.entregaCieActiva && (
                <>
                    <Grid size={6} />
                    <GridFormField size={3} name="entregaCiePagadorPostal" />
                    <GridFormField size={3} name="entregaCiePagadorCie" />
                </>
            )}
            <GridFormField size={6} name="llibreEntitat" typeSwitch onChange={() => actualitzarLlibre(data.dir3Codi)} />
            <GridFormField size={6} name="oficinaEntitat" typeSwitch onChange={oficinaEntitat => getOficinesEntitat(oficinaEntitat, data.dir3Codi)} />
            {(data?.llibreEntitat || data?.oficinaEntitat) && (
                <>
                    <Grid size={6}>
                        {data?.llibreEntitat && (
                            <>
                                <Box sx={{ display: 'flex', gap: 1 }}>
                                    <Box sx={{ flex: 1 }}>
                                        <FormField name="llibreNom" />
                                    </Box>
                                    <Tooltip title={t("page.entitats.form.llibre.refrescar")} placement="top">
                                        <Button variant="outlined" sx={{ minWidth: 0 }} onClick={() => getLlibreEntitat(data.dir3Codi)}>
                                            <Icon fontSize='small'>refresh</Icon>
                                        </Button>
                                    </Tooltip>
                                </Box>
                                {!data?.llibreNom && (
                                    <Typography variant="caption" color="text.secondary" display="block" >
                                        {t("page.entitats.form.llibre.error")}
                                    </Typography>
                                )}
                            </>
                        )}
                    </Grid>
                    <Grid size={6}>
                        {data?.oficinaEntitat && (
                            <FormField
                                name="oficina"
                                type="enum"
                                options={oficinaOptions}
                            />
                        )}
                    </Grid>
                </>
            )}
            {/*{data?.oficinaEntitat && (*/}
            {/*    <select*/}
            {/*        value={data?.oficina ?? ""}*/}
            {/*        onChange={(event) =>*/}
            {/*            apiRef.current?.setFieldValue(*/}
            {/*                "oficina",*/}
            {/*                event.target.value*/}
            {/*            )*/}
            {/*        }*/}
            {/*    >*/}
            {/*        <option value="">Select an office</option>*/}

            {/*        {oficines.map((oficina) => (*/}
            {/*            <option key={oficina.codi} value={oficina.codi}>*/}
            {/*                {oficina.nom}*/}
            {/*            </option>*/}
            {/*        ))}*/}
            {/*    </select>*/}
            {/*)}*/}
            <GridFormField size={12} name="descripcio" type="textarea" />
        </Grid>
    );
};

export const EntitatFormContent: React.FC<{ setSubtitle?: (subtitle: string) => void }> = ({ setSubtitle = () => {} }) => {

    const { t } = useTranslation();
    const { data } = useFormContext();
    const initialTab = useTabParam();
    React.useEffect(() => {
        setSubtitle(data?.codi + ', ' + data?.nom);
    }, [data, setSubtitle]);

    const tipusDocsTabLabel = (
        <Badge badgeContent={data.tipusDocCount} color="primary">
            {t('page.entitats.form.tabs.tipusDocs')}
        </Badge>
    );
    const aplicacionsTabLabel = (
        <Badge badgeContent={data.aplicacioCount} color="primary">
            {t('page.entitats.form.tabs.aplicacions')}
        </Badge>
    );
    const permisosTabLabel = (
        <Badge badgeContent={data.aclEntryCount} color="primary">
            {t('page.entitats.form.tabs.permisos')}
        </Badge>
    );
    const tabs = [
        t('page.entitats.form.tabs.dades'),
        t('page.entitats.form.tabs.personalitzar'),
        { label: tipusDocsTabLabel },
        { label: aplicacionsTabLabel },
        { label: permisosTabLabel },
    ];
    return (
        <FormTabs tabs={tabs} tabIndexesWithGrids={[2, 3, 4]} initialIndex={initialTab}>
            <FormTabContent index={0} showOnCreate>
                <EntitatFormTabDades />
            </FormTabContent>
            <FormTabContent index={1}>
                <EntitatFormTabPersonalitzar />
            </FormTabContent>
            <FormTabContent index={2} grid>
                <EntitatFormTabTipusDocs />
            </FormTabContent>
            <FormTabContent index={3} grid>
                <EntitatFormTabAplicacions />
            </FormTabContent>
            <FormTabContent index={4} grid>
                <EntitatFormTabPermisos />
            </FormTabContent>
        </FormTabs>
    );
};

export const EntitatForm: React.FC = () => {

    const { t } = useTranslation();
    const { isReady, id, hiddenBackButton } = useEntitatId();
    const titol = id != null ? t('page.entitats.form.titleUpdate') : t('page.entitats.form.titleCreate');
    const [subtitle, setSubtitle] = React.useState<string>();
    return (
        isReady && (<>
            <PageTitle title={titol}></PageTitle>
            <FormPage>
                <ScreenFrame
                    icon={(hiddenBackButton ? icons.entitatActual : icons.entitat)}
                    title={titol}
                    subtitle={id != null ? subtitle : undefined}
                    beforeTitle={hiddenBackButton ? undefined : <FormBackButton />}>
                    <FormScreen>
                        <MuiForm
                            resourceName="entitatResource"
                            id={id}
                            title={FORM_NO_TITLE}
                            hiddenBackButton={hiddenBackButton ? true : undefined}
                            createLink="./{{id}}"
                            //updateLink="../../"
                            componentProps={{ style: { height: '100%' } }}
                            commonFieldComponentProps={{ size: 'small' }}
                        >
                            <EntitatFormContent setSubtitle={setSubtitle} />
                        </MuiForm>
                    </FormScreen>
                </ScreenFrame>
            </FormPage>
        </>)
    );
};

export default EntitatForm;
