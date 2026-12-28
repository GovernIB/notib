import {useEffect, useRef} from 'react';
import { useTranslation } from 'react-i18next';
import { Outlet } from 'react-router-dom';
import Alert from '@mui/material/Alert';
import Box from '@mui/material/Box';
import CircularProgress from '@mui/material/CircularProgress';
import { CssBaseline } from '@mui/material';
import { ThemeProvider, useTheme } from '@mui/material/styles';
import { envVar, ResourceApiProvider } from 'reactlib';
import goibLogoLight from './assets/goib_logo_light.svg';
import goibLogoDark from './assets/goib_logo_dark.svg';
import notibLogoLight from './assets/NOT_DRA_COL.svg';
import notibLogoDark from './assets/NOT_DRA_COL_blanc.svg';
import { BaseApp } from './components/BaseApp';
import DrassanaFooter from './components/DrassanaFooter';
import NotibProvider from './components/NotibProvider';
import NotibAuthProvider from './components/NotibAuthProvider';
import FormInitialTabProvider from './components/FormInitialTabProvider';
import {useNotibContext, ROLE_SUPER, ROLE_APLICACIO} from './components/NotibContext';
import { lightTheme } from './theme';
import { getMenuEntries } from './routeAccess';
import {
    APPBAR_PADDING_LEFT,
    FOOTER_HEIGHT,
    HEADER_HEIGHT,
    LOGO_BOX_LEFT,
    LOGO_HEIGHT,
    LOGO_SEPARATOR_GAP,
    MENU_WIDTH,
} from './utils/layout';
import SseProvider from "./components/SseClient.tsx";
import {UserPreferencesProvider, useUserPreferences} from "./components/UserProfile.tsx";
import TemaProvider from "./components/TemaProvider.tsx";
import { useCapsaleraColors, useEntitatSession } from './components/Session.tsx';

export const envVars = {
    VITE_API_URL: import.meta.env.VITE_API_URL,
    VITE_API_PUBLIC_URL: import.meta.env.VITE_API_PUBLIC_URL,
    VITE_API_BASE_URL: import.meta.env.VITE_API_BASE_URL,
    VITE_API_SUFFIX: import.meta.env.VITE_API_SUFFIX,
    VITE_APP_VERSION: import.meta.env.VITE_APP_VERSION,
};

export const getEnvApiUrl = () => {

    const envApiPublicUrl = envVar('VITE_API_PUBLIC_URL', envVars);
    const envApiUrl = envVar('VITE_API_URL', envVars);
    if (envApiPublicUrl || envApiUrl) {
        return (envApiPublicUrl ?? envApiUrl).trim();
    }
    const envApiBaseUrl = envVar('VITE_API_BASE_URL', envVars);
    const envApiSuffix = envVar('VITE_API_SUFFIX', envVars) ?? '/api';
    if (envApiBaseUrl) {
        return (envApiBaseUrl + envApiSuffix).trim();
    }
    return (window.location.protocol + '//' + window.location.host + ':' + window.location.port + envApiSuffix).trim();
};

const version = '0.0.0';

type FaviconLink = { href: string; type?: string; sizes?: string };

// Els mateixos que declara index.html (public/): SVG i PNG per als navegadors sense suport d'SVG
const defaultFavicons: FaviconLink[] = [
    { href: `${import.meta.env.BASE_URL}favicon.svg`, type: 'image/svg+xml' },
    { href: `${import.meta.env.BASE_URL}favicon.png`, type: 'image/png', sizes: '32x32' },
];

// Substitueix tots els <link rel="icon">: si només se'n canviàs un, el navegador podria triar l'altre
const changeFavicon = (entitatFaviconUrl?: string) => {
    const head = document.getElementsByTagName('head')[0];
    head.querySelectorAll("link[rel~='icon']").forEach((link) => link.remove());

    const favicons: FaviconLink[] = entitatFaviconUrl ? [{ href: entitatFaviconUrl }] : defaultFavicons;
    favicons.forEach(({ href, type, sizes }) => {
        const link = document.createElement('link');
        link.rel = 'icon';
        if (type) link.type = type;
        if (sizes) link.setAttribute('sizes', sizes);
        link.href = href;
        head.appendChild(link);
    });
};

// Les imatges de l'entitat arriben en base64 i sense el tipus. El navegador dedueix el de les binàries
// encara que digui PNG, però un SVG només el pinta si s'indica. És l'únic format admès que és text XML.
const isSvgBase64 = (img: string): boolean => /^(\xEF\xBB\xBF)?\s*</.test(atob(img.slice(0, 64)));

export const getImgFromBytes = (img: string): string | undefined => {
    return img ? `data:${isSvgBase64(img) ? 'image/svg+xml' : 'image/png'};base64,${img}` : undefined;
};


const InnerApp: React.FC = () => {
    const { t } = useTranslation();
    const { estilMenu } = useUserPreferences();
    const { isReady, currentRole, currentEntitatId } = useNotibContext();
    const menuEntries = getMenuEntries(currentRole, t);
    const theme = useTheme();
    const mode = theme.palette.mode;
    const isDark = theme.palette.mode === 'dark';
    const bgColor= mode === 'light' ? theme.palette.background.paper : undefined;
    const { value: entitat } = useEntitatSession();
    const capsalera = useCapsaleraColors();
    const currentRoleSuperOrEntitatSelected= currentRole === ROLE_SUPER || currentRole === ROLE_APLICACIO || currentEntitatId != null;
    // Mentre es canvia de rol o d'entitat, isReady torna a ser false momentàniament i, per tant, també
    // currentRoleSuperOrEntitatSelected (l'entitat es reinicia fins que se'n selecciona una de nova).
    // Sense distingir-ho de la situació real "l'usuari no té accés a cap entitat", es mostraria
    // momentàniament aquest avís cada vegada. Un cop seleccionat una vegada es manté el menú visible
    // (les seves entrades ja reflecteixen el nou rol) i, al contingut, no es mostra l'avís fins que
    // isReady torna a ser true i encara no hi ha entitat seleccionada.
    const hasBeenSelectedRef = useRef(false);
    if (currentRoleSuperOrEntitatSelected) {
        hasBeenSelectedRef.current = true;
    }
    useEffect(() => {
        changeFavicon(getImgFromBytes(entitat?.conf?.favicon));
    }, [entitat?.conf?.favicon]);
    const logoColor = mode === 'light' ? notibLogoLight : notibLogoDark;
    return (
        <BaseApp
            code="NOTIB"
            logo={getImgFromBytes(entitat?.conf?.logo) || (isDark ? goibLogoDark : goibLogoLight)}
            logoStyle={{
                // El logo del Govern és més ample que la caixa: s'hi ajusta sense deformar-se.
                '& img': { height: LOGO_HEIGHT + 'px', maxWidth: '100%', objectFit: 'contain', display: 'block' },
                // El separador vertical ha de caure sobre la vora dreta del menú obert, i omplir
                // l'alçada de la capçalera. El botó de menú duu un marge esquerre de -12 i un dret de
                // 16, així que la caixa del logo arrenca a LOGO_BOX_LEFT. Fixant-ne l'amplada (en
                // comptes de deixar que la mida del logo mani) la vora cau sempre a MENU_WIDTH.
                width: MENU_WIDTH - LOGO_BOX_LEFT + 'px',
                boxSizing: 'border-box',
                alignSelf: 'stretch',
                borderRight: `1px solid ${theme.palette.divider}`,
                display: 'flex',
                alignItems: 'center',
                justifyContent: 'flex-end',
                // Substitueix el mr/pt/pr de la llibreria (l'sx s'hi fusiona al final).
                mr: 0,
                pt: 0,
                pl: 0,
                pr: LOGO_SEPARATOR_GAP + 'px',
            }}
            title={
                <img
                    style={{ marginLeft: LOGO_SEPARATOR_GAP + 'px', height: LOGO_HEIGHT + 'px', verticalAlign: 'middle' }}
                    src={logoColor}
                    alt="Notib"
                />
            }
            version={version}
            availableLanguages={['ca', 'es']}
            menuEntries={(currentRoleSuperOrEntitatSelected || hasBeenSelectedRef.current) ? menuEntries : undefined}
            menuAppearance={estilMenu}
            appbarBackgroundColor={capsalera.fons ? capsalera.fons : bgColor}
            // El botó de menú duu ml -12, així que amb APPBAR_PADDING_LEFT queda centrat a la
            // mateixa columna que les icones del menú lateral. L'alçada mínima substitueix els 64px
            // que la llibreria dona a la barra.
            appbarStyle={{
                color: capsalera.lletra,
                paddingLeft: APPBAR_PADDING_LEFT + 'px',
                minHeight: HEADER_HEIGHT + 'px',
            }}
            footerHeight={FOOTER_HEIGHT}
            // El peu va per flux, no fixat: l'arrel de l'aplicació ocupa l'alçada de la finestra
            // (veure frameSx a BaseApp.tsx), així que queda sempre a baix i sense tapar el contingut.
            footer={
                <div style={{ height: FOOTER_HEIGHT + 'px', overflow: 'hidden' }}>
                    <DrassanaFooter title="NOTIB" backgroundColor="#5F5D5D" />
                </div>
            }
        >
            {currentRoleSuperOrEntitatSelected ? (
                <Outlet />
            ) : isReady ? (
                <Alert severity="error">{t('app.noEntitat')}</Alert>
            ) : (
                <Box sx={{ display: 'flex', justifyContent: 'center', pt: 4 }}>
                    <CircularProgress />
                </Box>
            )}
        </BaseApp>
    );
};

export const App = () => {
    const apiUrl = getEnvApiUrl();
    // Autenticació amb la sessió de servidor, sense token al navegador (veure NotibAuthProvider).
    return (
        <NotibAuthProvider apiUrl={apiUrl}>
            <ResourceApiProvider apiUrl={apiUrl}>
                <ThemeProvider theme={lightTheme}>
                    <CssBaseline />
                    <NotibProvider>
                        <SseProvider>
                            <TemaProvider>
                                <UserPreferencesProvider>
                                        <FormInitialTabProvider>
                                            <InnerApp />
                                        </FormInitialTabProvider>
                                </UserPreferencesProvider>
                            </TemaProvider>
                        </SseProvider>
                    </NotibProvider>
                </ThemeProvider>
            </ResourceApiProvider>
        </NotibAuthProvider>
    );
};

export default App;
