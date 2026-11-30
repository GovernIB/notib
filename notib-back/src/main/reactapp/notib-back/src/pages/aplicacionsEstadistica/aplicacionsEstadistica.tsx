import { useTranslation } from 'react-i18next';
import {
    GridPage,
    MuiDataGridColDef,
    useMuiDataGridApiRef,
} from 'reactlib';
import {  useDatagridPageSizeOptionsProps } from '../../hooks/useDataGrid';
import PageTitle from "../../components/PageTitle.tsx";
import ScreenFrame from '../../components/ScreenFrame';
import { icons } from '../../utils/icons';
import StyledMuiGrid from "../../components/StyledMuiGrid.tsx";
import {useGridApiRef} from "@mui/x-data-grid-pro";
import {formatDate} from "../../utils/dateUtils.ts";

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

// const springFilterBuilder = (data: any) => {
//     return filterBuilder.and(
//         filterBuilder.eq('entitat.id', data?.entitat?.id),
//         filterBuilder.like('assumpte', data.assumpte),
//         data?.dataInici && filterBuilder.gte('dataInici', `'${formatStartOfDay(data?.dataInici)}'`),
//         data?.dataFinal && filterBuilder.lte('dataFinal', `'${formatEndOfDay(data?.dataFinal)}'`),
//         filterBuilder.eq('avisNivell', `'${data?.avisNivell}'`),
//         filterBuilder.eq('actiu', `'${data?.actiu}'`)
//     );
// };
//
// const ContentFilter: React.FC = () => {
//     return (
//         <>
//             <GridFormField size={{ xs: 12, sm: 6, md: 2.5 }} name="entitat" />
//             <GridFormField size={{ xs: 12, sm: 6, md: 3 }} name="assumpte" />
//             <GridFormField size={{ xs: 12, sm: 6, md: 1.75 }} name="dataInici" />
//             <GridFormField size={{ xs: 12, sm: 6, md: 1.75 }} name="dataFinal" />
//             <GridFormField size={{ xs: 12, sm: 6, md: 1.5 }} name="avisNivell" />
//             <GridFormField size={{ xs: 12, sm: 6, md: 1 }} name="actiu" />
//         </>
//     );
// };

export const AplicacionsEstadistica = () => {

    const { t } = useTranslation();
    // const { filterComponent, ...filterDataGridProps } = useDatagridFilterProps(
    //     'aplicacioEstadisticaResource',
    //     'FILTER_APLICACIO_ESTADISTICA',
    //     springFilterBuilder,
    //     <ContentFilter />
    // );
    const pageSizeOptionsDataGridProps = useDatagridPageSizeOptionsProps();
    const datagridApiRef = useGridApiRef();
    const gridApiRef = useMuiDataGridApiRef();
    return (
        <>
            <PageTitle title={t('page.aplicacioEstadistica.grid.title')}></PageTitle>
            <GridPage>
                <ScreenFrame icon={icons.avis} title={t('page.aplicacioEstadistica.grid.title')}>
                    {/*{filterComponent}*/}
                    <StyledMuiGrid
                        resourceName="aplicacioEstadisticaResource"
                        datagridApiRef={datagridApiRef}
                        apiRef={gridApiRef}
                        columns={columns}
                        paginationActive
                        persistentStateActive
                        persistentStateClearPageSortPropsOnTopLevelRouteChange
                        /*{...filterDataGridProps}*/
                        {...pageSizeOptionsDataGridProps}
                        selectionActive
                        toolbarHideCreate
                        rowHideUpdateButton
                        rowHideDeleteButton
                        popupEditActive
                    />
                </ScreenFrame>
            </GridPage>
        </>
    );
};

export default AplicacionsEstadistica;
