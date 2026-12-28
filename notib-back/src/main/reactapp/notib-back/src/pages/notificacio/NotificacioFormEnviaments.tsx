import React from 'react';
import { useTranslation } from 'react-i18next';
import Grid from '@mui/material/Grid';
import Paper from '@mui/material/Paper';
import Alert from '@mui/material/Alert';
import Typography from '@mui/material/Typography';
import Button from '@mui/material/Button';
import Icon from '@mui/material/Icon';
import IconButton from '@mui/material/IconButton';
import {MuiForm, useFormApiRef, useFormContext} from 'reactlib';
import Dir3SearchInput from '../../components/Dir3SearchInput';
import GridFormField from '../../components/GridFormField';
import { useDadesProcediment } from './DadesProcediment.tsx'

const NotificacioFormEnviamentPersonaFormContent: React.FC<{ interessat?: boolean, isSir?: boolean }> = (props) => {

    const { interessat, isSir } = props;
    const { t } = useTranslation();
    const { data, apiRef } = useFormContext();
    React.useEffect(() => {
        if (isSir) {
            apiRef.current?.setFieldValue('interessatTipus', 'ADMINISTRACIO');
        }
    }, [isSir]);
    if (isSir) {
        return <Dir3SearchInput name="dir3Codi" denominacio="nom"nif="nif" required />
    }
    return (
        <Grid container spacing={2}>
            <Grid size={12} sx={{ mb: 1 }}>
                {t('page.notificacio.form.interessats.' + (interessat ? 'interessat' : 'representant'))}
            </Grid>
            <GridFormField size={6} name="interessatTipus" />
            {data.visibleDocumentTipus && <GridFormField size={6} name="documentTipus" />}
            {data.visibleNif && (
                <GridFormField
                    size={6}
                    name="nif"
                    label={t('page.notificacio.form.interessats.nifLabel.' + data?.interessatTipus)}
                    required={data?.requiredNif}
                />
            )}
            {data.visibleNom && <GridFormField size={6} name="nom" required={data.requiredNom} />}
            {data.visibleLlinatge1 && (<GridFormField size={6} name="llinatge1" required={data.requiredLlinatge1} />)}
            {data.visibleLlinatge2 && <GridFormField size={6} name="llinatge2" />}
            {data.visibleRaoSocial && (<GridFormField size={6} name="raoSocial" required={data.requiredRaoSocial} />)}
            {data.visibleDir3Codi && (<GridFormField size={6} name="dir3Codi" required={data.requiredDir3Codi} />)}
            {data.visibleTelefon && <GridFormField size={6} name="telefon" />}
            {data.visibleEmail && (<GridFormField size={6} name="email" required={data.requiredEmail} />)}
            {data.visibleIncapacitat && <GridFormField size={6} name="incapacitat" />}
        </Grid>
    );
};

const NotificacioFormEnviamentPersona: React.FC<{ index?: number; indexKey?: number; interessat?: boolean; isSir?: boolean }> = (props) => {

    const { index, indexKey, interessat, isSir } = props;
    const [currentPersonaFieldValidationErrors, setCurrentPersonaFieldValidationErrors] = React.useState<any[]>();
    const {
        data: parentFormData,
        fieldErrors: parentFieldErrors,
        apiRef: parentFormApiRef,
    } = useFormContext();

    React.useEffect(() => {
        const errorPrefix = interessat ? 'titularInfo' : 'representantsInfo[' + index + ']';
        const currentPersonaFieldValidationErrors = parentFieldErrors
            ?.filter((e) => e.field.startsWith(errorPrefix))
            .map((e) => ({ ...e, field: e.field.substring(errorPrefix.length + 1) }));
        setCurrentPersonaFieldValidationErrors(currentPersonaFieldValidationErrors);
    }, [parentFieldErrors]);

    const handleDataChange = (data: any) => {
        if (interessat) {
            parentFormApiRef.current?.setFieldValue('titularInfo', data);
        } else {
            if (parentFormData?.representantsInfo != null) {
                const representantsWithData = parentFormData?.representantsInfo?.map((e: any) =>
                    e.id === indexKey ? { id: indexKey, ...data } : e
                );
                parentFormApiRef.current?.setFieldValue('representantsInfo', representantsWithData);
            } else {
                const representantsWithData = [{ id: indexKey, ...data }];
                parentFormApiRef.current?.setFieldValue('representantsInfo', representantsWithData);
            }
        }
    };

    return (
        <MuiForm
            resourceName="personaResource"
            onDataChange={handleDataChange}
            validationErrors={currentPersonaFieldValidationErrors}
            initOnChangeRequest
            hiddenToolbar
            commonFieldComponentProps={{ size: 'small' }}
            componentProps={{ sx: { mb: 3 } }}
        >
            <NotificacioFormEnviamentPersonaFormContent interessat={interessat} isSir={isSir} />
        </MuiForm>
    );
};

type NotificacioFormProps = {
    forceEntregaPostalActiva: boolean;
};

const NotificacioFormEnviamentEntregaPostal: React.FC<NotificacioFormProps> = ({ forceEntregaPostalActiva }) => {

    const [currentEntregaPostalFieldValidationErrors, setCurrentEntregaPostalFieldValidationErrors] = React.useState<any[]>();
    const { fieldErrors: parentFieldErrors, apiRef: parentFormApiRef,} = useFormContext();
    const { t } = useTranslation();
    const formApiRef = useFormApiRef();
    const { data } = useFormContext()
    let entregaPostalActiva = data.entregaPostalActiva;
    React.useEffect(() => {
        if (forceEntregaPostalActiva) {
            formApiRef.current?.setFieldValue('entregaPostalActiva', true);
        }
    }, [forceEntregaPostalActiva, formApiRef]);
    React.useEffect(() => {
        const errorPrefix = 'entregaPostalInfo';
        const currentEntregaPostalFieldValidationErrors = parentFieldErrors
            ?.filter((e) => e.field.startsWith(errorPrefix))
            .map((e) => ({ ...e, field: e.field.substring(errorPrefix.length + 1) }));
        setCurrentEntregaPostalFieldValidationErrors(currentEntregaPostalFieldValidationErrors);
    }, [parentFieldErrors]);
    const handleDataChange = (data: any) => {
        parentFormApiRef.current?.setFieldValue('entregaPostalInfo', data);
    };
    return (forceEntregaPostalActiva &&
        <>
            <GridFormField size={12} name="entregaPostalActiva"/>
            {entregaPostalActiva &&
                <>
                    <Grid size={12}>
                        <Typography variant="h6" component="h4" sx={{mt: 3, mb: 2, borderBottom: 1, borderColor: 'divider'}}>
                            {t('page.notificacio.form.entregaPostal.title')}
                        </Typography>
                    </Grid>

                    <Grid size={12}>
                <MuiForm
                    resourceName="entregaPostalResource"
                    onDataChange={handleDataChange}
                    validationErrors={currentEntregaPostalFieldValidationErrors}
                    initOnChangeRequest
                    hiddenToolbar
                    commonFieldComponentProps={{size: 'small'}}
                    componentProps={{sx: {mb: 3}}}
                >
                    <EntregaPostalFields />
                </MuiForm>
                    </Grid>
                </>
            }
        </>
    );

};
const EntregaPostalFields: React.FC = () => {

    const { data } = useFormContext();
    const defaultsInitializedRef = React.useRef(false);

    React.useEffect(() => {
        if (!data) {
            return;
        }
        if (!defaultsInitializedRef.current) {
            if (!data.domiciliConcretTipus) {
                data.domiciliConcretTipus = 'NACIONAL';
            }
            if (!data.domiciliPaisCodiIso && data.domiciliConcretTipus === 'NACIONAL') {
                data.domiciliPaisCodiIso = 'ES';
            }
            if (!data.domiciliProvinciaCodi && data.domiciliConcretTipus === 'NACIONAL') {
                data.domiciliProvinciaCodi = '07';
            }
            defaultsInitializedRef.current = true;
        }
        if (data.domiciliConcretTipus === 'ESTRANGER') {
            data.domiciliPaisCodiIso = '';
            data.domiciliProvinciaCodi = '';
        }
    }, [data, data?.domiciliConcretTipus]);

    const domiciliConcretTipus = data?.domiciliConcretTipus ?? 'NACIONAL';

    const nacional = domiciliConcretTipus === 'NACIONAL';
    const estranger = domiciliConcretTipus === 'ESTRANGER';
    const apCorreus = domiciliConcretTipus === 'APARTAT_CORREUS';
    const senseNormalitzar = domiciliConcretTipus === 'SENSE_NORMALITZAR';
    return (
        <Grid container spacing={2}  sx={{
            width: '100%',
            minWidth: 0,
        }}>
            <GridFormField size={4} name="domiciliConcretTipus" />
            <Grid size={6}></Grid>
            {senseNormalitzar ? (
                <>
                    <GridFormField size={12} name="domiciliLinea1" required />
                    <GridFormField size={12} name="domiciliLinea2" required />
                    <GridFormField size={12} name="domiciliCodiPostal" required />
                </>
            ) : (
                <>
                    <GridFormField size={4} name="domiciliViaTipus" required={nacional}/>
                    <GridFormField size={8} name="domiciliViaNom" required={nacional || estranger}/>
                    {apCorreus && <GridFormField size={4} name="domiciliApartatCorreus" required={apCorreus} />}
                    <GridFormField size={4} name="domiciliNumeracioNumero" required={nacional} />
                    <GridFormField size={4} name="domiciliNumeracioPuntKm" required={nacional} />
                    <GridFormField size={4} name="domiciliPortal" />
                    <GridFormField size={4} name="domiciliEscala" />
                    <GridFormField size={4} name="domiciliPlanta" />
                    <GridFormField size={4} name="domiciliPorta" />
                    <GridFormField size={4} name="domiciliBloc" />
                    <GridFormField size={4} name="domiciliCodiPostal" required />
                    {estranger && <GridFormField size={6} name="domiciliPaisCodiIso" autocomplete required  />}
                    {(nacional || apCorreus) && (
                        <>
                            <GridFormField size={6} name="domiciliProvinciaCodi"  autocomplete required={nacional || apCorreus} />
                            <GridFormField size={6}
                               name="domiciliMunicipiCodiIne"
                               autocomplete required={nacional || apCorreus}
                               requestParams={data?.domiciliProvinciaCodi != null ? { domiciliProvinciaCodi: data.domiciliProvinciaCodi } : undefined}
                            />
                        </>
                    )}
                    <GridFormField size={6} name="domiciliPoblacio" required />
                    <GridFormField size={6} name="domiciliComplement" />
                </>
            )}
        </Grid>
    );
};


const NotificacioFormEnviament: React.FC<{ index: number; indexKey: number; handleRemove: (indexKey: number) => void; canDelete?: boolean; }> = (props) => {

    const { index, indexKey, handleRemove, canDelete } = props;
    const { t } = useTranslation();
    const [titularInitialized, setTitularInitialized] = React.useState<boolean>(false);
    const [ambRepresentant, setAmbRepresentant] = React.useState<boolean>(false);
    const [currentEnviamentFieldValidationErrors, setCurrentEnviamentFieldValidationErrors] = React.useState<any[]>();
    const [currentEnviamentGlobalValidationErrors, setCurrentEnviamentGlobalValidationErrors] = React.useState<any[]>();
    const {data: parentFormData, fieldErrors: parentFieldErrors, apiRef: parentFormApiRef,} = useFormContext();
    // const {isReady: apiIsReady, artifactAction: apiAction,} = useResourceApiService('procedimentResource');

    // const [forceEntregaPostalActiva, setForceEntregaPostalActiva] = React.useState(false);

    const { forceEntregaPostalActiva } = useDadesProcediment(parentFormData);
    React.useEffect(() => {
        const errorPrefix = 'enviamentsInfo[' + index + ']';
        const currentEnviamentFieldValidationErrors = parentFieldErrors
            ?.filter((e) => e.field.startsWith(errorPrefix) && e.field !== errorPrefix)
            .map((e) => ({ ...e, field: e.field.substring(errorPrefix.length + 1) }));

        setCurrentEnviamentFieldValidationErrors(currentEnviamentFieldValidationErrors);

        const currentEnviamentGlobalValidationErrors = parentFieldErrors
            ?.filter((e) => e.field === errorPrefix)
            .map((e) => ({ ...e, field: e.field.substring(errorPrefix.length + 1) }));

        setCurrentEnviamentGlobalValidationErrors(currentEnviamentGlobalValidationErrors);
    }, [parentFieldErrors]);

    const handleDataChange = (data: any, initial: boolean) => {
        const enviamentsWithData = parentFormData?.enviamentsInfo?.map((e: any) =>
            e.id === indexKey ? { id: indexKey, ...data } : e
        );
        parentFormApiRef.current?.setFieldValue('enviamentsInfo', enviamentsWithData);
        if (!initial) {
            if (titularInitialized) {
                parentFormApiRef.current?.setModified(true);
            }
            setTitularInitialized(data.titularInfo != null);
        }
    };

    const isSir = parentFormData?.enviamentTipus === 'SIR';

    return (
        <Paper sx={{ px: 2, py: 1, mb: 2 }}>
            <Grid container spacing={2}>
                <Grid size={10}>
                    <Typography variant="h6" component="h3">
                        {t('page.notificacio.form.enviaments.title')} {index + 1}
                    </Typography>
                </Grid>
                <Grid size={2} sx={{ textAlign: 'right' }}>
                    {canDelete && (
                        <IconButton
                            title={t('page.notificacio.form.enviaments.remove')}
                            onClick={() => handleRemove(indexKey)}
                            color="error"
                        >
                            <Icon fontSize="small">delete</Icon>
                        </IconButton>
                    )}
                </Grid>
                {currentEnviamentGlobalValidationErrors?.length ? (
                    <Grid size={12}>
                        <Alert severity="error">
                            {currentEnviamentGlobalValidationErrors.map((e, i) => (
                                <React.Fragment key={i}>
                                    {e.message}
                                    <br />
                                </React.Fragment>
                            ))}
                        </Alert>
                    </Grid>
                ) : null}
                <Grid size={12}>
                    <MuiForm
                        resourceName="notificacioEnviamentResource"
                        onDataChange={handleDataChange}
                        validationErrors={currentEnviamentFieldValidationErrors}
                        hiddenToolbar
                        componentProps={{ sx: { mb: 2 } }}
                        commonFieldComponentProps={{ size: 'small' }}
                    >
                        <Grid container spacing={2}>
                            <GridFormField size={12} name="serveiTipus" />
                            {/*{parentFormData?.enviamentTipus === 'SIR' && (*/}
                            {/*    <Grid size={12}>*/}
                            {/*        <Dir3SearchInput name="sirTitularDir3Codi" required />*/}
                            {/*    </Grid>*/}
                            {/*)}*/}
                            {/*{parentFormData?.enviamentTipus !== 'SIR' && (*/}
                                <Grid size={12} sx={{ mt: 1 }}>
                                    <NotificacioFormEnviamentPersona interessat isSir={isSir}/>
                                    {ambRepresentant && (<NotificacioFormEnviamentPersona index={0} indexKey={indexKey}/>)}
                                    {!isSir && (<Button
                                        variant="contained"
                                        startIcon={<Icon>{ambRepresentant ? 'remove' : 'add'}</Icon>}
                                        onClick={() => setAmbRepresentant((r) => !r)}
                                        size="small"
                                    >
                                        {ambRepresentant
                                            ? t('page.notificacio.form.interessats.remove')
                                            : t('page.notificacio.form.interessats.add')}
                                    </Button>)}
                                </Grid>
                            {/*)}*/}
                           <NotificacioFormEnviamentEntregaPostal forceEntregaPostalActiva={forceEntregaPostalActiva && !isSir}/>

                        </Grid>
                    </MuiForm>
                </Grid>
            </Grid>
        </Paper>
    );
};

export const NotificacioFormEnviaments: React.FC = () => {

    const { t } = useTranslation();
    const { data, apiRef: formApiRef } = useFormContext();
    const enviamentsInfo = data?.enviamentsInfo;

    const handleAddClick = () => {
        formApiRef.current?.setFieldValue('enviamentsInfo', [...(enviamentsInfo ?? []), { id: new Date().valueOf() },]);
    };
    const handleRemoveClick = (indexKey: number) => {
        formApiRef.current?.setFieldValue('enviamentsInfo', enviamentsInfo.filter((e: any) => e.id !== indexKey));
    };

    return (
        <>
            <Typography variant="h6" component="h2" sx={{ mt: 3, mb: 2, borderBottom: 1, borderColor: 'divider' }}>
                {t('page.notificacio.form.tabs.enviaments')}
            </Typography>
            {enviamentsInfo?.map((enviament: any, index: number) => (
                <NotificacioFormEnviament
                    key={enviament.id}
                    index={index}
                    indexKey={enviament.id}
                    handleRemove={handleRemoveClick}
                    canDelete={enviamentsInfo.length > 1}
                />
            ))}
            {data?.enviamentTipus !== 'SIR' && (
                <Button
                    variant="contained"
                    startIcon={<Icon>add</Icon>}
                    onClick={handleAddClick}
                    size="small"
                >
                    {t('page.notificacio.form.enviaments.add')}
                </Button>
            )}
        </>
    );
};

export default NotificacioFormEnviaments;
