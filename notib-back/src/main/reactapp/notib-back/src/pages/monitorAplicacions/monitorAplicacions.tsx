import React from 'react';
import { useTranslation } from 'react-i18next';
import {
    GridPage,
    MuiDataGridColDef,
    useMuiDataGridApiRef,
    springFilterBuilder as filterBuilder,
    useFilterApiRef,
    MuiFilter,
    FilterApiRef,
    MuiDataGridApiRef,
} from 'reactlib';
import {useDatagridPageSizeOptionsProps} from '../../hooks/useDataGrid';
import PageTitle from "../../components/PageTitle.tsx";
import ScreenFrame from '../../components/ScreenFrame';
import { icons } from '../../utils/icons';
import StyledMuiGrid from "../../components/StyledMuiGrid.tsx";
import {useGridApiRef} from "@mui/x-data-grid-pro";
import {formatDate, formatEndOfDay, formatStartOfDay} from "../../utils/dateUtils.ts";
import GridFormField from "../../components/GridFormField.tsx";
import { Box, Icon, IconButton } from '@mui/material';
import Grid from '@mui/material/Grid';

const columns: MuiDataGridColDef[] = [
    {
        field: 'aplicacio',
        flex: 2,
    },
    {
        field: 'createdDate',
        fieldType: 'dateTime',
        flex: 2,
        valueFormatter: (value: any) => formatDate(value),
    },
    {
        field: 'lastModifiedDate',
        fieldType: 'dateTime',
        flex: 2,
        valueFormatter: (value: any) => formatDate(value),
    },
    {
        field: 'url',
        flex: 4,
    },
    {
        field: 'versioApi',
        flex: 1,
    },
    {
        field: 'numCrides',
        flex: 1,
    },
];

const springFilterBuilder = (data: any) => {
    return filterBuilder.and(
        filterBuilder.like('aplicacio.usuariCodi', data?.aplicacio),
        filterBuilder.like('url', data.url),
        filterBuilder.gte('numCrides', data.numCrides),
        filterBuilder.eq('versioApi', `'${data.versioApi}'`),
        data?.createdDateInici && filterBuilder.gte('createdDate', `'${formatStartOfDay(data?.createdDateInici)}'`),
        data?.createdDateFinal && filterBuilder.lte('createdDate', `'${formatEndOfDay(data?.createdDateFinal)}'`),
        data?.lastModifiedDateInici && filterBuilder.gte('lastModifiedDate', `'${formatStartOfDay(data?.lastModifiedDateInici)}'`),
        data?.lastModifiedDateFinal && filterBuilder.lte('lastModifiedDate', `'${formatEndOfDay(data?.lastModifiedDateFinal)}'`),
    );
};

const ContentFilter: React.FC<{ filterApiRef: FilterApiRef; gridApiRef: MuiDataGridApiRef }> = (props) => {
    const { filterApiRef } = props;
    const { t } = useTranslation();
    const handleButtonClick = () => filterApiRef.current?.clear();
    return (
        <Grid container spacing={2}>
            <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="aplicacio" />
            <GridFormField size={{ xs: 12, sm: 6, md: 4.5 }} name="url" />
            <GridFormField size={{ xs: 12, sm: 6, md: 2 }} name="numCrides" />
            <GridFormField size={{ xs: 12, sm: 6, md: 2 }} name="versioApi" type="enum" />
            <GridFormField size={{ xs: 12, sm: 6, md: 2.5 }} name="createdDateInici" />
            <GridFormField size={{ xs: 12, sm: 6, md: 2.5 }} name="createdDateFinal" />
            <GridFormField size={{ xs: 12, sm: 6, md: 2.5 }} name="lastModifiedDateInici" />
            <GridFormField size={{ xs: 12, sm: 6, md: 2.5 }} name="lastModifiedDateFinal" />
            <Grid size={1.5}>
                <Box sx={{ display: 'flex', justifyContent: 'flex-end' }}>
                    <IconButton onClick={handleButtonClick} title={t('comu.neteja')} aria-label={t('comu.neteja')}>
                        <Icon>{icons.neteja}</Icon>
                    </IconButton>
                </Box>
            </Grid>
        </Grid>
    );
};

const MonitorAplicacionsFilter: React.FC<{ gridApiRef: MuiDataGridApiRef }> = (props) => {
    const { gridApiRef } = props;
    const filterApiRef = useFilterApiRef();
    return (
        <MuiFilter
            resourceName="monitorAplicacioResource"
            code="FILTER_MONITOR_APLICACIO"
            apiRef={filterApiRef}
            springFilterBuilder={springFilterBuilder}
            componentProps={{ sx: { mb: 2, mt: 0 } }}
            commonFieldComponentProps={{ size: 'small' }}
        >
            <ContentFilter filterApiRef={filterApiRef} gridApiRef={gridApiRef} />
        </MuiFilter>
    );
};

export const MonitorAplicacions = () => {

    const { t } = useTranslation();
    const pageSizeOptionsDataGridProps = useDatagridPageSizeOptionsProps();
    const datagridApiRef = useGridApiRef();
    const gridApiRef = useMuiDataGridApiRef();
    return (
        <>
            <PageTitle title={t('page.monitorAplicacio.grid.title')}></PageTitle>
            <GridPage>
                <ScreenFrame icon={icons.monitorAplicacions} title={t('page.monitorAplicacio.grid.title')}>
                    <StyledMuiGrid
                        resourceName="monitorAplicacioResource"
                        datagridApiRef={datagridApiRef}
                        apiRef={gridApiRef}
                        columns={columns}
                        paginationActive
                        persistentStateActive
                        persistentStateClearPageSortPropsOnTopLevelRouteChange
                        {...pageSizeOptionsDataGridProps}
                        selectionActive
                        toolbarHideCreate
                        rowHideUpdateButton
                        rowHideDeleteButton
                        popupEditActive
                        toolbarAdditionalRow={<MonitorAplicacionsFilter gridApiRef={gridApiRef} />}
                    />
                </ScreenFrame>
            </GridPage>
        </>
    );
};

export default MonitorAplicacions;
