const translationEs = {
    common: {
        save: "Guarda",
        update: 'Modifica',
        delete: 'Borra',
        actualitza: "Actualiza",
        cancel: "Cancela",
        close: 'Cierra',
        clear: 'Limpia',
        filter: 'Filtra',
        filterCount_one: '{{num}} filtro aplicado',
        filterCount_other: '{{num}} filtros aplicados',
        advancedSearch: 'Búsqueda avanzada',
        advancedSearchOpen: 'Abre la búsqueda avanzada',
        advancedSearchClose: 'Cierra la búsqueda avanzada',
        copiat: 'Copiado correctamente',
        refresh: 'Refresca',
        create: 'Crea',
        processing: 'Procesando...',
        optionNotFound: '{{value}} - (No encontrado)',
        boolean: {
            true: "Si",
            false: "No",
        },
        actions: "Acciones",
        download: "Descarga",
        undo: 'Deshacer',
        cerca: 'Buscar',
        actiu: "Activo",
        inactiu: "Inactivo",
        action: {
            exec: 'Ejectua',
            cancel: 'Cancela',
        },
        report: {
            generate: 'Genera',
            cancel: 'Cancel·la',
        }
    },
    app: {
        loading: 'Iniciando NOTIB',
        sessio: {
            caducada: 'La sesión ha caducado. Vuelve a iniciar la sesión para continuar.',
            iniciar: 'Inicia la sesión',
            error: 'No se ha podido obtener la sesión del usuario.',
            tornarAProvar: 'Vuelve a intentarlo',
        },
        avisos: {
            mostra: 'Muestra el detalle del aviso',
            amaga: 'Oculta el detalle del aviso',
            tanca: 'Minimiza el aviso',
            nivell: {
                INFO: 'Información',
                WARNING: 'Advertencia',
                ERROR: 'Error',
            },
            chip: '{{nivell}}: {{count}}',
            chipRestaura: 'Muestra los avisos de nivel «{{nivell}}» que has minimizado',
            chipBuit: 'Ningún aviso de nivel «{{nivell}}»',
        },
        noEntitat: 'Este usuario no tiene acceso a ninguna entidad',
        sensePermisos: 'Este usuario no tiene ningún permiso para acceder a la aplicación',
        menu: {
            home: 'Inicio',
            config: 'Configuración',
            monitoritza: 'Monitorización',
            entitats: 'Entidades',
            avisos: 'Avisos',
            propietats: 'Propiedades de configuración',
            currentEntitat: 'Entidad actual',
            organsGestors: 'Unidades organizativas',
            procediments: 'Procediments',
            serveis: 'Serveis',
            grups: 'Grupos',
            enviaments: 'Envios',
            pagadorsPostals: 'Operadores postales',
            pagadorsCie: 'Centros de impresión y ensobrado',
            notificacions: 'Remesas',
            integracions: 'Integraciones',
            monitorAplicacions: 'Aplicaciones',
            excepcions: 'Excepciones',
            cache: "Cache de aplicaciones",
            canviCodiUsuaris: "Cambio de códigos de usuarios",
            activemq: "Monitor ActiveMQ",
            notificacionsCallbacksError: "Notificaciones callback erroneas",
            enviamentMassiu: "Envíos masivos",
            nouEnviamentmassiu: "Nuevo envío masivo",
            consultaEnviamentmassiu: "Consulta envíos masivos",
            gestio: "Gestión",
            errorRegistre: "Remesas con error de registro",
            notificacioEsborrades: "Remesas eliminadas",
            callbackPendent: "Callback pendientes",
            accionsMassives: "Consulta acciones masivas",
            permisosUsuari: "Permisos de usuario",
            metriques: "Métricas"
        },
    },
    page: {
        home: {
            toolbar: {
                title: 'Bienvenidos a NOTIB',
                subtitle: 'Aplicación para gestionar y enviar las notificaciones de la CAIB',
            },
        },
        entitats: {
            grid: {
                title: 'Entidades',
                popupResourceTitle: "entidad",
            },
            accio: {
                modificar: "Modifica",
                configurar: "Configura",
                resetActOrgans: "Reset act. Órganos",
                esborrar: "Borra",
                activar: "Activa",
                activarOk: "Entitat activada correctament",
                desactivar: "Desactiva",
                desactivarOk: "Entitat desactivada correctament",
            },
            form: {
                titleCreate: 'Crear entidad',
                titleUpdate: 'Modificar entidad',
                tabs: {
                    dades: 'Datos',
                    personalitzar: 'Personalizar',
                    tipusDocs: 'Tipos doc.',
                    aplicacions: 'Aplicaciones cliente',
                    permisos: 'Permisos',
                },
                resourceNames: {
                    aplicacio: 'aplicación cliente',
                    permis: 'permiso',
                },
                personalitzar: {
                    capsalera: 'Cabecera',
                    temaClar: 'Configuración para el tema claro',
                    temaFosc: 'Configuración para el tema oscuro'
                },
                tipusDocuments: {
                    tableColumn: {
                        tipusDoc: 'Tipo de documento',
                        actiu: 'Activo',
                    },
                    enable: {
                        success: 'Tipo de documento activado',
                        error: 'Error al activar el tipo de documento',
                    },
                    disable: {
                        success: 'Tipo de documento desactivado',
                        error: 'Error al desactivar el tipo de documento',
                    },
                },
                permisos: {
                    usuariAllowed: 'Usuario',
                    admEntitatAllowed: 'Adm. entidad',
                    admLecturaAllowed: 'Adm. lectura',
                    aplicacioAllowed: 'Aplicación',
                },
                llibre: {
                    refrescar: "Refrescar libro",
                    error: "No se ha encontrado ningún libro con el código dir3 especificado"
                }
            },
        },
        avisos: {
            grid: {
                title: 'Avisos',
                popupResourceTitle: "aviso",
                nou: 'Nuevo aviso',
                nouTooltip: 'Crea un nuevo aviso'
            },
            accionsMassives: {
                activar: { title: 'Activa', ok: 'Avisos activados correctamente' },
                desactivar: { title: 'Desactiva', ok: 'Avisos desactivados correctamente' },
                esborrar: { title: 'Borra', ok: 'Avisos borrados correctamente' },
            },
            accio: {
                modificar: "Modifica",
                esborrar: "Borra",
                activar: "Activa",
                activarOk: "Aviso activado correctamente",
                desactivar: "Desactiva",
                desactivarOk: "Aviso desactivado correctamente",
                error: "Error ejecutando la acción",
            },
            form: {
                titleCreate: 'Crear aviso',
                titleUpdate: 'Modificar aviso',
            },
        },
        grups: {
            grid: {
                title: 'Grupos',
                popupResourceTitle: 'grupo',
                nou: 'Nuevo grupo',
                nouTooltip: 'Crea un nuevo grupo'
            },
        },
        organs: {
            grid: {
                title: 'Unidades organizativas',
                viewSwitch: 'Vista en árbol',
                groupColumn: 'Órgano gestor',
                popupDialogTitle: 'órgano gestor',
                sync: {
                    title: 'Actualizar órganos y procedimientos',
                    dialogTitle: 'Actualizar órganos y procedimientos',
                    dialogButton: {
                        cancel: 'Cancelar',
                        tancar: 'Cerrar',
                        sincronitzar: 'Sincronizar',
                        descarregarJson: 'Descargar órganos JSON',
                        descarregarJsonError: 'Se ha producido un error descargando el JSON, consulte los logs',
                        descarregarPdf: 'Descargar PDF',
                        creacions: "Nuevos",
                        modificacions: "Cambios en atributos",
                        substitucions: "Sustituciones",
                        extincions: "Extinguidas",
                        fusions: "Fusiones",
                        divisions: "Divisiones",
                        senseCanvis: "Sin cambios",
                    },
                    success: 'Cambios aplicados con éxito',
                    oficines: {
                        title: "Actualitza oficinas",
                        success: "Oficinas actualizadas correctamente",
                        error: "Se ha producido un error actualizando las oficinas, consulte los logs",
                        cancel: 'Cancelar',
                        actualitzar: "Actualizar"
                    }
                },
                syncCombined: {
                    title: 'Actualizar órganos y procedimientos',
                    dialogTitle: 'Actualizar órganos y procedimientos',
                    nota: 'Se sincronizarán órganos, permisos, procedimientos, servicios y oficinas SIR.',
                    cancelar: 'Cancelar',
                    sincronitzar: 'Sincronizar',
                    success: 'Actualización completada correctamente',
                },
            },
            form: {
                titleCreate: 'Crear órgano gestor',
                titleUpdate: 'Modificar órgano gestor',
                tabs: {
                    dades: 'Datos',
                    permisos: 'Permisos',
                },
                resourceNames: {
                    permis: 'permiso',
                },
                permisos: {
                    tipus: 'Tipos',
                    grantedAuthority: {
                        user: 'Usuario',
                        role: 'Rol',
                    },
                    administrador: 'Administrador',
                    administradorTooltip: 'Asigna el perfil de administrador de órgano.',
                    consulta: 'Consulta',
                    consultaTooltip: 'Da permiso para consultar las notificaciones y comunicaciones (SIR y no SIR creadas con este órgano o un órgano hijo como órgano emisor).',
                    processar: 'Procesar',
                    processarTooltip: 'Permite marcar las notificaciones y comunicaciones (SIR y no SIR creadas con este órgano o un órgano hijo como órgano emisor) en un estado final como procesadas, siempre que hayan sido creadas desde la misma aplicación cliente, y no vía API REST.',
                    gestio: 'Gestión',
                    gestioTooltip: 'Da acceso a la pestaña de acciones del detalle de las notificaciones y comunicaciones (SIR y no SIR creadas con este órgano o un órgano hijo como órgano).',
                    comuns: 'Procedimientos y servicios comunes',
                    comunsTooltip: 'Permite realizar notificaciones y comunicaciones (SIR y no SIR) sobre todos los procedimientos y servicios comunes con este órgano o un órgano hijo como órgano emisor, siempre que el procedimiento o servicio no requiera permiso directo.',
                    notificacions: 'Notificaciones',
                    notificacionsTooltip: 'Permite realizar notificaciones sobre todos los procedimientos y servicios que pertenecen a este órgano o un órgano hijo, siempre que el procedimiento o servicio no requiera permiso directo.',
                    comunicacions: 'Comunicaciones',
                    comunicacionsTooltip: 'Permite realizar comunicaciones sobre todos los procedimientos y servicios que pertenecen a este órgano o un órgano hijo, siempre que el procedimiento o servicio no requiera permiso directo.',
                    sir: 'Comunicaciones SIR',
                    sirTooltip: 'Permite realizar comunicaciones SIR sobre todos los procedimientos y servicios que pertenecen a este órgano o un órgano hijo, siempre que el procedimiento o servicio no requiera permiso directo.',
                    comSenseProc: 'Comunicaciones sin procedimiento',
                    comSenseProcTooltip: 'Permite realizar comunicaciones (SIR y no SIR) sin procedimiento ni servicio con este órgano o un órgano hijo como órgano emisor, siempre que el procedimiento o servicio no requiera permiso directo.',
                },
            },
        },
        propietats: {
            title: 'Propiedades de configuración',
            empty: 'No hay propiedades',
            noEditable: 'No editable: el valor se define en los ficheros de propiedades del servidor',
            entitats: {
                label: 'Valores por entidad',
            },
            accio: {
                sync: {
                    label: 'Sincroniza con JBoss',
                    confirm:
                        'Se copiará a la base de datos el valor que los ficheros de propiedades del servidor definen para las propiedades editables, y se perderán los valores guardados desde esta pantalla. ¿Quieres continuar?',
                    ok: 'Las propiedades se han sincronizado correctamente',
                    error: 'No se han podido sincronizar las propiedades',
                },
            },
        },
        propietatsConfiguracio: {
            grid: {
                title: 'Propiedades configurables',
            },
            form: {
                titleCreate: 'Crear propiedad configurable',
                titleUpdate: 'Modificar propiedad configurable',
            },
        },
        procediments: {
            grid: {
                title: 'Procedimientos',
                nou: 'Nuevo procedimiento',
                nouTooltip: 'Crea un nuevo procedimiento',
                popupResourceTitle: 'procediment',
                sync: {
                    title: "Actualizar procedimientos",
                    confirmacio: "¿Quieres actualizar los procedimientos con la información de ROLSAC?",
                    actualitzar: "Actualizar",
                    cancelar: "Cancelar",
                    success: "Procedimientos actualizados correctamente",
                    error: "Error actualizando los procedimientos",
                },
                netejarCache: {
                    title: "Limpia memoria cache",
                    success: "Memoria cache limpiada correctamente",
                    error: "Error limpiando la memoria cache"
                },
                accions: {
                    activar: {
                        title: "Activa",
                        success: "El procedimiento se ha activado correctamente",
                        error: "Error activando el procedimiento",
                    },
                    desactivar: {
                        title: "Desactiva",
                        success: "El procedimiento se ha desactivado correctamente",
                        error: "Error desactivando el procedimiento",
                    },
                    actualitzar: {
                        title: "Actualiza procedimiento",
                        success: "El procedimiento se ha actualizado correctamente",
                        error: "Error actualizando el procedimiento",
                    },
                    syncManual: {
                        title: "Sincronización manual",
                        success: "El procedimiento se ha marcado para actualizarse de forma manual",
                        error: "Error marcando el procedimiento para sincronización manual",
                    },
                    syncAuto: {
                        title: "Sincronización automática",
                        success: "El procedimiento se ha marcado para actualizarse de forma automática",
                        error: "Error marcando el procedimiento para sincronización automática",
                    },
                },
            },
            form: {
                titleCreate: 'Crear procedimiento',
                titleUpdate: 'Modificar procedimiento',
                tabs: {
                    dades: 'Datos',
                    grups: 'Grupos',
                    permisos: 'Permisos',
                },
                grups: {
                    tableColumn: {
                        grup: 'Grupo',
                        actiu: 'Activo',
                    },
                    enable: {
                        success: 'Grupo activado',
                        error: 'Error activando el grupo',
                    },
                    disable: {
                        success: 'Grupo desactivado',
                        error: 'Error desactivando el grupo',
                    },
                },
                permisos: {
                    consultaAllowed: 'Consulta',
                    consultaAllowedTooltip: 'Da permiso para consultar las notificaciones y comunicaciones (SIR y no SIR creadas con este procedimiento o servicio).',
                    procesAllowed: 'Procesar',
                    procesAllowedTooltip: 'Permite marcar las notificaciones y comunicaciones (SIR y no SIR creadas con este procedimiento o servicio) en un estado final como procesadas, siempre que hayan sido creadas de la misma aplicación cliente y no vía API RREST.',
                    gestioAllowed: 'Gestión',
                    gestioAllowedTooltip: 'Da acceso a la pestaña de acciones del detalle de las notificaciones y comunicaciones (SIR y no SIR con este procedimiento o servicio).',
                    notificacioAllowed: 'Notificaciones',
                    notificacioAllowedTooltip: 'Permite realizar notificaciones con este procedimiento o servicio.',
                    comunicacioAllowed: 'Comunicaciones',
                    comunicacioAllowedTooltip: 'Permite realizar comunicaciones con este procedimiento o servicio.',
                    comunicacioSirAllowed: 'Comunicaciones SIR',
                    comunicacioSirAllowedTooltip: 'Permite realizar comunicaciones SIR con este procedimiento o servicio.',
                },
            },
        },
        serveis: {
            grid: {
                title: 'Servicios',
                nou: 'Nuevo servicio',
                nouTooltip: 'Crea un nuevo servicio',
                popupResourceTitle: 'servei',
                sync: {
                    title: "Actualizar servicios",
                    actualitzar: "Actualizar",
                    cancelar: "Cancelar",
                    success: "Servicios actualizados correctamente",
                    error: "Error actualizando los servicios",
                },
                netejarCache: {
                    title: "Limpia memoria cache",
                    success: "Memoria cache limpiada correctamente",
                    error: "Error limpiando la memoria cache"
                }
            },
            form: {
                titleCreate: 'Crear servicio',
                titleUpdate: 'Modificar servicio',
                tabs: {
                    dades: 'Datos',
                    grups: 'Grupos',
                    permisos: 'Permisos',
                },
                resourceNames: {
                    permis: 'permiso',
                },
                grups: {
                    tableColumn: {
                        grup: 'Grupo',
                        actiu: 'Activo',
                    },
                    enable: {
                        success: 'Grupo activado',
                        error: 'Error activando el grupo',
                    },
                    disable: {
                        success: 'Grupo desactivado',
                        error: 'Error desactivando el grupo',
                    },
                },
                permisos: {
                    consultaAllowed: 'Consulta',
                    consultaAllowedTooltip: 'Da permiso para consultar las notificaciones y comunicaciones (SIR y no SIR creadas con este procedimiento o servicio).',
                    procesAllowed: 'Procesar',
                    procesAllowedTooltip: 'Permite marcar las notificaciones y comunicaciones (SIR y no SIR creadas con este procedimiento o servicio) en un estado final como procesadas, siempre que hayan sido creadas de la misma aplicación cliente y no vía API RREST.',
                    gestioAllowed: 'Gestión',
                    gestioAllowedTooltip: 'Da acceso a la pestaña de acciones del detalle de las notificaciones y comunicaciones (SIR y no SIR con este procedimiento o servicio).',
                    notificacioAllowed: 'Notificaciones',
                    notificacioAllowedTooltip: 'Permite realizar notificaciones con este procedimiento o servicio.',
                    comunicacioAllowed: 'Comunicaciones',
                    comunicacioAllowedTooltip: 'Permite realizar comunicaciones con este procedimiento o servicio.',
                    comunicacioSirAllowed: 'Comunicaciones SIR',
                    comunicacioSirAllowedTooltip: 'Permite realizar comunicaciones SIR con este procedimiento o servicio.',
                },
            },
        },
        pagadorPostal: {
            grid: {
                title: 'Operadores postales',
                nou: "Nuevo operador",
                nouTooltip: "Crea un nuevo operador postal",
                popupResourceTitle: 'operador postal',
            },
            form: {
                titleCreate: "Crear operador postal",
                titleUpdate: "Modificar operador postal",
            },
        },
        pagadorCie: {
            grid: {
                title: 'Centros de impresión y ensobrado',
                nou: "Nuevo centro",
                nouTooltip: "Crea un nuevo centro de impresión y ensobrado",
                popupResourceTitle: "centro de impresión y ensobrado",
            },
            form: {
                titleCreate: 'Crear centro de impresión y ensobrado',
                titleUpdate: 'Modificar centro de impresión y ensobrado',
                tabs: {
                    dades: 'Datos',
                    fulles: 'Formatos de hoja',
                    sobres: 'Formatos de sobre',
                },
            },
            actions : {
                esborrar: {
                    title: '¿Seguro que quieres eliminar los elementos seleccionados?',
                    button: 'Borrar',
                    ok: 'Eliminados correctamente',
                    error: 'Error inesperado',
                },
            },
        },
        notificacio: {
            grid: {
                title: 'Remesas',
                detall: 'Detalle',
                new: {
                    title: 'Nuevo envio',
                    NOTIFICACIO: 'Notificación',
                    COMUNICACIO: 'Comunicación',
                    SIR: 'Comunicación SIR',
                },
                enviament: {
                    column: {
                        interessat: 'Interesado',
                        representant: {
                            title: 'Representante',
                            senseRepresentant: "Sin representante"
                        },
                        estatPostal: {
                            title: "Estado de entrega postal",
                            senseCie: "Sin entrega postal",
                            cieNotifica: "Entrega postal gestionada por Notifica"
                        },
                        estatTelematica: 'Estado de entrega telemática',

                    },
                    accions: 'Acciones',
                },
                column: {
                    detalls: 'Detalles',
                    mostrar: 'Mostrar envios',
                    ocultar: 'Ocultar envios',
                },
                accions: {
                    documentEnviat: "Documento enviado",
                    anular: {
                        botoTitle: "Anular",
                        modalTitle: "Anulación",
                        noReposta: "Error inesperado al anular",
                        noExecutades: "Identificadores de envíos no ejecutados: ",
                        respostesError: "Envíos con error de anulación: ",
                        ok: "Anulación realizada correctamente"
                    },
                    certificacio: "Certificación",
                    processat: "Marcar como processada",
                    processatTitle: "Marcar como procesada",
                    justificantEnviament: "Justificante de envio",
                    ampliarTermini: {
                        botoTitle: "Ampliar plazo",
                        modalTitle: "Ampliación de plazo",
                        noReposta: "Error inesperando ampliando plazo",
                        noExecutades: "Identificadores de envíos no ejecutados: ",
                        ok: "Ampliación de plazo realizada correctamente"
                    },
                    registrar: {
                        title: "Registrar notificación pendente",
                        button: "Registra",
                        noReposta: "Error inesperado al ejecutar la acción de registrar",
                        noExecutades: "Identificadores de remeses no ejecutadas: ",
                        repostesError: "Remeses con error al enviar a registrar: ",
                        ok: "La remesa se ha enviado a registrar",
                    },
                    editar: "Editar",
                    esborrar: {
                        title: "Eliminar",
                        ok: "La remesa se ha eliminado correctamente"
                    },
                },
                procediment: 'Procedimiento',
                servei: 'Servicio',
                notificacionsEsborrades: {
                    title: " eliminadas",
                    recuperar: "Recuperar"
                },
                notificacionsErrorRegistre: {
                    title: " con error de registro",
                },
                notificacionsCallbackError: {
                    title: " amb error en el último l'últim callback",
                }
            },
            form: {
                title: {
                    NOTIFICACIO: {
                        create: 'Crear notificación',
                        update: 'Modificar notificación',
                    },
                    COMUNICACIO: {
                        create: 'Crear comunicación',
                        update: 'Modificar comunicación',
                    },
                    SIR: {
                        create: 'Crear comunicación SIR',
                        update: 'Modificar comunicación SIR',
                    },
                },
                tabs: {
                    remesa: 'Información de la remesa',
                    enviaments: 'Envios',
                    documents: 'Documentos adjuntos',
                    metodesEnviament: "Métodos de envío"
                },
                enviaments: {
                    title: 'Envio',
                    add: 'Añadir envio',
                    remove: 'Eliminar envio',
                },
                interessats: {
                    interessat: 'Interesado (titular en Notifica)',
                    representant: 'Representante (destinatario en Notifica)',
                    add: 'Añadir representante',
                    remove: 'Eliminar representante',
                    nifLabel: {
                        FISICA: 'NIF/NIE/identificador EIDAS',
                        JURIDICA: 'CIF/identificador EIDAS',
                        ADMINISTRACIO: 'NIF',
                        FISICA_SENSE_NIF: 'Número de documento',
                    },
                },
                documents: {
                    title: 'Adjunto',
                    add: 'Añadir adjunto',
                    remove: 'Eliminar adjunto',
                    helperText: {
                        attachment: {
                            noSir: 'El tamaño máximo del documento es de 10 MB. Los formatos admitidos son PDF y ZIP.',
                            sir: 'El tamaño máximo del documento es de 10 MB. Máximo de 15 MB entre todos los documentos. Los formatos admitidos son JPG, JPEG, ODT, ODP, ODS, ODG, DOCX, XLSX, PPTX, PDF, PNG, RTF, SVG, TIFF, TXT, XML y XSIG.',
                        },
                        normalitzat:
                            'Está la primera página del documento preparada para el ensobrado?',
                    },
                },
                entregaPostal: {
                    title: "Entrega postal"
                },
                camps: {
                    procediment: 'Procedimiento',
                    servei: 'Servicio',
                    procedimentComuns: 'Procedimientos comunes',
                    procedimentOrgans: 'Procedimientos de órganos gestores',
                    serveiComuns: 'Servicios comunes',
                    serveiOrgans: 'Servicios de órganos gestores',
                },
            },
            detail: {
                title: {
                    notificacio: 'Detalles de la notificación',
                    comunicacio: 'Detalles de la comunicación',
                    sir: 'Detalles de la comunicación SIR',
                    erroRegistre: "Detalles de la excepción"
                },
                tab: {
                    dades: 'Datos',
                    enviaments: 'Envios',
                    documents: 'Documentos',
                    registreEsdev: 'Registro de acontecimientos',
                    accions: 'Acciones',
                    historic: 'Histórico',
                },
                errorRegistre: {
                    data: "Fecha",
                    tipus: "Tipo",
                    error: "Error descripción"
                },
                errorCallback: {
                    data: "Fecha",
                    tipus: "Tipo",
                    error: "Error descripción"
                },
                dades: {
                    title: 'Datos de la notificación',
                    refrescar: "Refrescar la columna estado",
                    calculant: "Calculando el estado actualizado...",
                    anulada: "La remesa tiene uno o más envíos anulados",
                    errorCanviEstat: "Ha habido error notificando al cliente del cambio de estado...",
                    justificant: 'Justificante',
                    grup: {
                        title: 'Grupo',
                        codi: "Codigo",
                        nom: "Nombre",
                    },
                    documents: {
                        title: 'Documento',
                        nom: "Nombre archivo",
                        normalitzat: "Normalizado",
                        csv: "Generar CSV",
                        descarregarDocument: "Document enviado",
                    },
                    pagadorPostal: {
                        title: "Datos del pagador postal",
                        organismePagadorNom: "Organismo pagador",
                        contracteNum: "Número de contrato",
                        facturacioClientCodi: "Código del cliente",
                        contracteDataVig: "Fecha de vigencia del contrato",
                    },
                    pagadorCie: {
                        title: "Datos del pagador CIE",
                        organismeEmissor: "Organismo emisor",
                        vigencia: "Fecha de vigencia del contrato",
                    },
                    enviaments: {
                        title: 'Envio',
                        interessat: "Interesado",
                        destinataris: "Representantes",
                        senseDestinataris: "Sin destinatarios",
                        estat: "Estado",
                        registre: {
                            title: "Registro",
                            registreNumeroFormatat: "Núm. registro",
                            registreData: "Fecha registro",
                            registreEstat: "Estado registro",
                            sirRecepcioData: "Fecha recepción SIR",
                            registreMotiu: "Motivo",
                            sirRegDestiData: "Fecha registro SIR",
                            registreOficinaNom: "Oficina",
                            registreLlibreNom: "Libro",
                            noRegistrat: "No registrado",
                            certificacio: "Certificación",
                            noCertificacio: "Sin certificación",
                            notificaCertificacioData: "Fecha",
                            notificaCertificacioMime: "Tipo MIME",
                            notificaCertificacioOrigen: "Origen",
                            notificaCertificacioMetadades: "Metadatos",
                            notificaCertificacioCsv: "CSV",
                            notificaCertificacioTipus: "Tipos",
                            notificaCertificacioArxiuTipus: "Tipos de archivo",
                            notificaCertificacioNumSeguiment: "Núm. seguimiento",
                            certificacioNom: 'Documento'
                        },
                    },
                },
                accions: {
                    success: "Acción enviada a ejecutar correctamente",
                    error: "Error al enviar a ejecutar la acción. Consultar la pestaña de eventos per má información",
                    noAccions: "No hay acciones disponibles para este envio",
                    enviarCallback: 'Envia canvio de estado al cliente',
                    enviarEntregaPostal: 'Reenviar la entrega postal',
                    enviarEntregaPostalButton: 'Reenvía la entrega postal',
                    registrar: {
                        title: "Registrar notificación pendiente",
                        button: "Registra",
                        noReposta: "Error inesperado al ejectuar la acción de registrar",
                        noExecutades: "Identificadores de remesas no ejecutadas: ",
                        repostesError: "Remesas con error al enviar a registrar: ",
                        ok: "La remesa s'ha enviado a registrar"
                    },
                    enviarNotifica: {
                        title: "Envía notificación registrada a Notific@",
                        button: "Envía"
                    },
                    reactivarEstatNotifica: {
                        title: 'Reactivar estado de Notific@',
                        button: 'Reactivar estado'
                    },
                    reactivarSir: {
                        title: 'Reactivar consulta SIR',
                        button: 'Reactiva'
                    },
                    reactivarErrors: {
                        title: 'Reactiva envíos con error',
                        button: 'Reactiva'
                    },
                    reenviaErrors: {
                        title: 'Reenvía envíos con error',
                        button: 'Reenvía'
                    }
                },
            },
        },
        enviament: {
            grid: {
                title: 'Envios',
                detalls: 'Detalles',
                remesa: 'Remesa',
                anular: 'Anular',
                ampliarTermini: 'Ampliar terminio'
            },
            detail: {
                title: 'Detalles del envio',
                tab: {
                    dades: {
                        title: 'Datos',
                        enviaments: 'Datos del envio',
                        interessat: 'Datos del interesado',
                        titularInfo: {
                            nif: "Nif",
                            nom: "Nombre",
                            llinatges: "Apellidos",
                            telefon: "Teléfono",
                            email: "Email",
                        },
                    },
                    notifica: {
                        title: 'Notific@',
                        titleSir: "SIR",
                        datat: 'Datado',
                        certificacio: 'Certificación',
                        noEnviat: 'Este envío todavía no ha sido enviado',
                        notificacioNoEnviat: 'Esta notificación no ha sido enviada a Notific@',
                        refrescarEstat: {
                            titleButton: 'Refrescar estado',
                            success: "Estado del envío refrescado con éxito",
                            error: "Error refrescando el estado del envío",
                        },
                    },
                    registre: {
                        title: 'Registro',
                        dadesRegistre: 'Datos del registro',
                        noEnviada: "Esta notificación no ha sido enviada al registro",
                    },
                    entregaPostal: {
                        title: 'Entrega postal',
                        cieEstat: "Estado",
                        cieEstatPendent: "La entrega postal no ha sido enviada o se ha enviado con errores. Ver pestaña de eventos para más información",
                        cieEstatData: "Estado fecha",
                        cieId: "Identificador Notifica",
                        cieDatatErrorDescripcio: "Estado descripción",
                        cieDatatOrigen: "Origen",
                        cieDatatReceptorNif: "Receptor NIF",
                        cieDatatReceptorNom: "Receptor nombre",
                        cieDatatNumSeguiment: "Núm. seguimiento",
                        cieErroni: "L'entrega CIE no es podrà donar d'alta ja que dona errors al crear-la al CIE",
                        refrescarEstat: {
                            titleButton: 'Refrescar estado',
                            success: "Estado del envío postal refrescado con éxito",
                            error: "Error refrescando el estado del envío postal",
                        },
                        cancelar: {
                            titleButton: 'Cancelar',
                            success: "Envío postal enviado a cancelar con éxito",
                            error: "Error cancelando el envío postal",
                        },
                        cancelarEntregaPostal: "Cancelar entrega postal",
                        certificacio: "Certificación",
                        cieCertificacioData: "Data",
                        cieCertificacioMime: "Tipo MIME",
                        cieCertificacioOrigen: "Origen",
                        cieCertificacioMetadades: "Metadatos",
                        cieCertificacioCsv: "CSV",
                        cieCertificacioTipus: "Tipos",
                        cieCertificacioArxiuTipus: "Tipos de archivo",
                        cieCertificacioNumSeguiment: "Núm. seguimiento",
                        cieCertificacioArxiuNom: "Documento",
                        descarregarCertificacio: 'Descargar',
                    },
                    registreEsdev: {
                        title: 'Registro de acontecimientos',
                        estatError: "Evento procesado con error",
                        estatSuccess: "Evento procesado con éxito",
                    },
                    historic: {
                        title: "Histórico",
                    },
                    stateMachine: {
                        title: "State Machine",
                        estatOrigen: "Estado origen",
                        event: "Evento",
                        taulaEstatsTitle: "Operacions que es realitzen al enviar events",
                        descarregarDiagrama: "Descargar diagrama",
                        missatge:"Atención! No alterar los estados de la state machine ni enviar eventos sin conocer las repercusiones que pueden tener estas acciones. " +
                            "En caso de duda consultar antes de hacer nada. En cualquier caso solo hacerlo si la remesa se encuentra en un estado incoherente.",
                        accioResultant: {
                            header: "Acción resultante",
                            registrar: "Registrado",
                            resetIntentsRegistre: "Resetea intentos registro",
                            reintentarRegistre: "Reintenta registro",
                            errorRegistre: "Error de registro",
                            registreOk: "Registro ok",
                            enviarNotifica: "Envia a Notific@",
                            notificaOk: "Notific@ ok",
                            notificaError: "Error de Notific@",
                            reintentNotifica: "Reintenta envío a Notific@",
                            finalitzaRemesa: "Finaliza remesa",
                            resetIntentsNotifica: "Resetea intentos de Notific@",
                            consultaEstatEnviament: "Consulta estado envío",
                            consultaEstatEnviamentOk: "Consulta estado envío ok",
                            consultaEstatEnviamentError: "Consulta estat envío error",
                            reintentarConsultaEstatEnviament: "Reintenta consulta estado envío",
                            consultaEnviamentSir: "Consulta envío SIR",
                            consultaEnviamentSirOk: "Consulta SIR ok",
                            consultaEnviamentSirError: "Consulta SIR error",
                            reintentarConsultaEnviamentSir: "Reintenta consulta SIR",
                            finalitzarComunicacioSir: "Finaliza comunicación SIR"
                        }
                    },
                },
            },
        },
        accioMassiva : {
            grid: {
                title: 'Acciones Masivas',
                nou: 'Nueva acción masiva',
                tipus: 'Tipo',
                createdDate: 'Fecha creación',
                dataInici: 'Fecha inicio',
                dataFi: 'Fecha fin',
                createdBy: 'Código usuario',
                okErrorPendent: 'Ok/Error/Pendiente',
                progres: 'Progreso',
                elements: {
                    itol: 'Elemento de la acción masiva',
                    referencia: 'Referencia',
                    data: 'Fecha',
                    estat: 'Estado',
                    errorDesc: 'Error descripción',
                    estatFinalitzat: 'Finalitzado',
                    estatError: 'Error',
                    estatPendent: 'Pendiente'
                }
            },
            accions: {
                labelBoto: "Acciones masivas",
                selectAll: "Seleccionar todo",
                deselectAll: "Desmarcar todo",
                executant: "Processant acció massiva",
                noExecutades: "Identificadores no ejecutables: ",
                respostesError: "Identificadores con error: ",
                marcarProcessades: {
                    label: "Marca com procesadas",
                    tooltip: "Marca las remesas que se encuentran en un estado final como procesadas",
                    ok: "La acción de ampliar plazo se ha mandado a ejectuar correctamente"
                },
                reintentarRegistre: {
                    label: "Reintentar registro",
                    tooltip: "Reseta los intentos de registro",
                    ok: "La acción de reintentar registro se ha mandado a ejecutar correctamente"
                },
                actualitzarEstat: {
                    label: "Actualiza el estado",
                    tooltip: "Actualitza el estado (SIR y Notific@) de les remesas que no se encuentran en un estado final",
                    ok: "La acción de actualitzar el estado se manado a ejecutar"
                },
                reenviarAmbError: {
                    label: "Vuelve a enviar las que han dado error",
                    tooltip: "Vuelve a enviar las remesas que han dado error durante el proceso de registro o de envio a Notifica y han agotado el número máximo de intentos",
                    ok: "La acción reenviar con error se ejecutado correctamente",
                },
                esborrar: {
                    label: "Elimina",
                    tooltip: "Marca la remesa como elimianda y no la muestra en el listado",
                    ok: "La acción de eliminar se ha realizado correctamente"
                },
                exportarFullCalcul: {
                    label: "Exporta a hoja de cálculo",
                    tooltip: "Exporta el listado de remesas a un archivo de hoja de cálculo en format ods",
                    ok: "La exportación se ha realizado con éxito"
                },
                justificantEnviament: {
                    label: "Descarga justificantes de envío",
                    tooltip: "Descarga el justificante de envío de las remesas seleccionadas",
                    ok: "Fichero ZIP de justificantes generado con éxito"
                },
                certificacioRecepcio: {
                    label: "Descarga certificaciones de recepción",
                    tooltip: "Descarga la certificación de recepción de las remesas seleccionadas"
                },
                anular: {
                    label: "Anular",
                    tooltip: "Anula las remesas enviadas a Notfic@ que no hayan sido notificadas",
                    ok: "La acción de anular se ha mandado a ejectuar correctamente"
                },
                ampliarTermini: {
                    label: "Ampliar plazo",
                    tooltip: "Amplia el plazo de cad-ucidad de las remesas seleccionadas",
                    ok: "La acción de ampliar plazo se ha mandado a ejectuar correctamente"
                },
                reactivarCanviEstat: {
                    label: "Vuelve a activar las consultas de cambio de estado",
                    tooltip: "Vuelve a activar las consultas de cambio de estado a Notific@ o a SIR si se han egotado el nombre máximo de intentos. Esta acción vuelve a poner el contador de intentos a cero hasta que se llegue, de nuevo, al número máximo de intentos",
                    ok: "La acción de reactivar la consulta de cambio de estado se ha mandado a ejectuar correctamente"
                },
                reactivarCallbacks: {
                    label: "Vuelve a activar el envio de callbacks",
                    tooltip: "Vuelve a activar el envio de callbacks a aplicaciones si se ha agotado el número máximo de intentos máximo. Esta acción vuelve a poner el contador de intentos a cero hasta que se llegue, de nuevo, al número máximo de intentos",
                    ok: "La acción de reactivar los callbacks se ha mandado a ejectuar correctamente"
                },
                notificacionsMovil: {
                    label: "Envia notificaciones móbil",
                    tooltip: "Envia notificaciones de cambio de estado a dispositivos móbiles (PUSH)",
                    ok: "La acción de enviar notifiaciones móbil se ha mandado a ejectuar correctamente"
                },
            },
        },
        notificacioMassiva: {
            grid: {
                title: 'Consulta de envíos masivos',
                nou: 'Nuevo envío masivo',
                nouTooltip: 'Crea un nuevo envío masivo',
                createdDate: 'Creada el',
                csvFilename: 'Notifiaciones',
                zipFilename: 'Documentos',
                csvTooltip: 'Descarregar fitxer CSV',
                zipTooltip: 'Descarregar document ZIP',
                estatValidacio: 'Validación CSV',
                estatProces: 'Estado',
                createdBy: 'Creada por',
                llegenda: {
                    numProcessats: "Num.envíos procesados",
                    numErronis: "Num.envíos erronios",
                    numCancelats: "Num.envíos cancelados",
                },
                accions : {
                    resum: 'Resumen',
                    descarregarResum: 'Descargar resumen',
                    errorsValidacio: 'Errores validación',
                    errorsExecucio: 'Errores execución',
                    posposar: {
                        title: 'Pospone',
                        success: "Notificación masiva pospuesta con éxito",
                        error: "Error posponiendo la notificación masiva"
                    },
                    reactivar: {
                        title: 'Reactiva',
                        success: "Notificación masiva reactivada con éxito",
                        error: "Error reactivando la notificación masiva"
                    },
                    mostrarRemeses: {
                        label: 'Muestra remesas',
                        msg1: 'Envío masivo del',
                        msg2: 'Usuario'
                    }
                },
                estats: {
                    PENDENT: 'Pendiente',
                    EN_PROCES: 'En procso',
                    EN_PROCES_AMB_ERRORS: 'En procos con errores',
                    FINALITZAT: 'Finalitzat',
                    FINALITZAT_AMB_ERRORS: 'Finalizado con errores',
                    ERRONIA: 'Errónia',
                    CANCELADA: 'Cancelada',
                    FINALITZAT_PARCIAL: 'Finalizado parcial'
                },
            },
            detall: {
                title: 'Detalle de la notificación masiva',
                dades: {
                    title: 'Dades',
                    csvFilename: 'Fitxer CSV amb els enviaments',
                    zipFilename: 'Fitxer ZIP amb els documents adjunts',
                    caducitat: 'Caducitat',
                    createdDate: 'Creada el',
                    email: 'Email',
                    createdBy: 'Creada per',
                },
                resum: {
                    title: 'Resum',
                    enviamentTipus: 'Tipo de envío',
                    codiDir3UnidadRemisora: 'Unidad remisora',
                    concepto: 'Concepto',
                    descripcio: 'Descripción',
                    prioridadServicio: 'Prioriad servicio',
                    nomComplert: 'Interesado',
                    errores: 'Errores validación',
                    errorsExecucio: 'Errores ejecución',
                    cancelada: 'Cancelada',
                    interssatSenseNif: " - Interessat sense NIF",
                    noRows: "Sin filas"
                }
            },
            form: {
                title: "Crear envío masivo",
                indicacions: {
                    title: 'Indicaciones para la cumplimentación del fichero de datos:',
                    indicacio1: 'El archivo de datos debe ser un fichero de texto plano (CSV) con los campos separados por puntos y comas. Los ficheros cuyos separadores sean diferentes fallarán (por ejemplo ",").',
                    indicacio2: 'La primera fila debe contener el encabezado de las columnas.'
                },
                csvFieldLabel: 'Fichero CSV con los envíos',
                csvFieldText: 'Solo se admite formato CSV. El tamaño máximo del document es de 2 Mb. El número máximo de notificaciones es de 999.',
                zipFieldLabel: 'Fichero ZIP con los documentos adjuntos',
                zipFieldText: 'Solo se admite formato ZIP. El tamaño máximo del document es de 15 Mb.',
                caducitat: 'Caducidad',
                email: 'Email de aviso cuando finalice la carga'
            }
        },
        integracio: {
            grid: {
                title: 'Monitor de integraciones',
            },
            detall: {
                title: 'Detalle del monitor de integración',
                descripcio: 'Descripción:',
                data: 'Fecha:',
                tipus: 'Tipo:',
                tipusEnum: {
                    enviament: 'Envío',
                    recepcio: 'Recepción',
                    processar: 'Procesar',
                },
                estat: 'Estado:',
                estatEnum: {
                    ok: 'Correcto',
                    warn: 'Alerta',
                    error: 'Error',
                },
                parametres: 'Parámetros',
                tootlipCopiarParametres: 'Copiar parámetros',
                tootlipCopiarError: 'Copiar error',
                tooltipCopiat: 'Copiado',
                error: 'Error',
                errorDescripcio: 'Descripción del error:',
                excepcioMessage: 'Mensaje de excepción:',
                excepcioStacktrace: 'Stacktrace',
                monitorSistema: "Monitor de sistema"
            },
        },
        monitorAplicacio: {
            grid: {
                title: "Monitor d'aplicaciones"
            }

        },
        excepcio: {
            grid: {
                title: "Excepciones",
                detallTitol: "Detalle de la excepción"
            }
        },
        cache: {
            grid: {
                title: "Cache de aplicaciones"
            },
            accions: {
                buidarMassiuOk: "Caches vaciadas correctamente",
                buidarOk: "Cache vaciada correctamente",
                buidar: "Vaciar cache",
                buidarMassiu: "Vaciar caches"
            }
        },
        activemq: {
            grid: {
                title: "Monitor ActiveMQ",
                missatges: "Mensajes",
                buidar: "Vaciar",
                buidarOk: "La cola se ha vaciado correctamente"
            },
            detail: {
                title: "Mensajes cola ",
                esborrar: "Eliminar",
                esborrarOk: "Mensaje eliminado correctamente",
                esborrarError: "Error eliminando el eensaje"
            },
            descargarJobScheduler: "JobScheduler JSON"

        },
        callbacks: {
            pendents: {
                grid: {
                    title: "Callbacks pendientes",
                    accions: {
                        enviar: {
                            title: "Enviar"
                        },
                        pausar: {
                            title: "Pausar"
                        },
                        activar: {
                            title: "Activar"
                        },
                        esborrar: {
                            title: "Eliminar"
                        }
                    },
                    accionsMassives: {
                        enviarPendents: {
                            label: "Enviar",
                            ok: "La acción de enviar los callbacks se ha enviado a ejecutar correctamente"
                        },
                        pausarPendents: {
                            label: "Pausar",
                            ok: "La acción de pausar los callbacks se ha enviado a ejecutar correctamente"
                        },
                        activarPendents: {
                            label: "Activar",
                            ok: "La acción de activar los callbacks se ha enviado a ejecutar correctamente"
                        },
                        esborrarPendents: {
                            label: "Eliminar",
                            ok: "La acción de eliminar los callbacks se ha enviado a ejecutar correctamente"
                        },
                    }
                },
            },
            error: {
                grid: {
                    title: "Notificaciones con error en el último callback",
                },
                accionsMassives: {
                    reenviar: {
                        label: "Reintenta callback",
                        ok: "Se han reenviado los callbacks con error"
                    }
                }
            }
        },
        monitorSistema :{
            title: "Monitor de sistema",
            tab : {
                sistema: {
                    title: "Sistema",
                    sistemaOperatiu: "Sistema operativo",
                    arquitectura: "Arquitectura",
                    processadors: "Procesadores",
                    jbossVersion: "Versión de Jboss",
                    applicationServerInfo: "Información del servidor de aplicaciones",
                    tempsFuncionant: "Tiempo funcionando",
                    jvmMemory: "Máquina virtual de Java",
                    disksUsage: "Disco y CPU",
                },
                fils: {
                    title: "Hilos de ejecución",
                },
                tasques: {
                    title: "Tareas en segundo plano",
                    restart: "Reiniciar",
                    restartOk: "Reiniciado correctamente",
                    restartSelect: "Reiniciar seleccionadas",
                    restartSelectOk: "Reiniciadas correctamente",
                },
            }
        },
        metriques: {
            title: "Métricas",
            llegenda: {
                title: "Leyenda",
                numExecTempsMig: "Número de ejecuciones x Tiempo medio de una ejecución (ms)",
                tempsMigExcecuio: "Tiempo medio de una ejecución (ms)",
                tempsMaxim: "Tiempo máximo (ms)"
            },
            excecucions: "ejecuciones",
            generics: "Genéricos",
            frequencia: "Frequéncia",
            mitjana: "Mediana",
            duracio: "Duración",
            percentils: "Percentils",
            exportaJson: "Exporta",
            importaJson: "Importa"
        },
        usuaris: {
            permisos: {
                grid: {
                    title: "Permisos d'usuari",
                    organsPermisDirecte: "Órganos con permiso directo",
                    organsPermisHeredat: "Órganos con los permisos heredados del padre",
                    procedimentPermisDirecte: "Procedimientos con permiso directo",
                    procedimentPermisOrgan: "Procedimientos con permiso por órgano",
                    columnes: {
                        nom: "Nombre",
                        organGestor: "Órgano gestor",
                        tipus: "Tipo",
                        principal: "Principal",
                    }
                }
            },
            canviCodi: {
                mapeig: "Mapeo de usuarios a actualizar",
                mapeigComentari: "Añade todas las entradas que quieras utilizando el formato 'codigo_actual=codigo_nuevo'. Ejemplo: e12345678Z=u123456",
                processant: "Procesando el cambio de código: {{antic}} -> {{nou}}",
                formatError: "El formato no es correcto. El formato debe ser 'codiAntic=codiNou' y los códigos no pueden tener espacios",
                anticEsActual: "No se puede cambiar el código del usuario actual",
                anticNotFound: "El usuario a modificar no existe",
                nouExists: "El usuario nuevo ya existe ({{antic}} -> {{nou}})",
                nouExistsDetall: "Si continúas, los dos usuarios se unificarán con este último.",
                canviCancelat: "Cambio cancelado",
                processats: "{{count}} registros procesados",
                botoModifica: "Modificar",
                botoTancar: "Cerrar",
                botoContinuar: "Continuar",
                botoCancelar: "Cancelar",
            },
        },
        forbidden: {
            message: 'No teniu accés a aquesta pàgina amb el rol actual',
        },
        notFound: {
            message: 'Pàgina no trobada',
        },
        sitemap: {
            title: "Mapa del sitio web",
            desc: "Acceso directo a todas las secciones principales de la aplicación."
        },
        accessibilitat: {
            utilitat: "Ver mapa del sitio web y accesibilidad",
            link: "Accesibilidad",
            title: "Declaración de Accesibilidad",
            intro: {
                title: "Introducción",
                p1Part1: "El Govern de les Illes Balears se ha comprometido a hacer accesible su sitio web y su aplicación para dispositivos móviles, de conformidad con",
                p1LinkText: "el Real Decreto 1112/2018",
                p1Part2: ", de 7 de septiembre, de accesibilidad de los sitios web y aplicaciones móviles del sector público.",
                p2Part1: "La presente declaración de accesibilidad se aplica al sitio web",
                p2Part2: "y excluye las páginas que conducen a enlaces externos.",
            },
            compliment: {
                title: "Situación de cumplimiento",
                introPart1: "Este sitio web es parcialmente conforme con",
                introLinkText: "el RD 1112/2018",
                introPart2: "a causa de las excepciones y de la falta de conformidad de los aspectos que se indican a continuación.",
            },
            noAccesible: {
                title: "Lista de contenido no accesible y explicación del motivo",
                item1: {
                    title: "Lista no ordenada mal construida (WCAG 1.3.1 Información y relaciones)",
                    desc1: "En las pantallas que pertenecen a un grupo del menú lateral (Gestión, Configuración, Monitoriza y Envíos masivos), el submenú desplegado se muestra dentro de un elemento contenedor (DIV) que es hijo directo de la lista (UL) del menú, en lugar de estar dentro de un elemento de lista (LI). En la pantalla de Propiedades también hay elementos de lista (LI) fuera de una lista. Los lectores de pantalla pueden anunciar de forma incorrecta la estructura y el número de elementos de estas listas.",
                    desc2: "Motivo: el menú lateral lo genera un componente de una biblioteca común a varias aplicaciones del Govern de les Illes Balears, que no se puede modificar de forma independiente en esta aplicación. Las entradas del menú ya se han corregido y está previsto corregir el submenú en una próxima versión de la biblioteca.",
                },
                item2: {
                    title: "Campos de formulario sin etiqueta asociada correctamente (WCAG 1.3.1 Información y relaciones y 3.3.2 Etiquetas o instrucciones)",
                    desc1: "Las etiquetas visibles de los desplegables de los filtros y de los formularios no están asociadas programáticamente al campo correspondiente, y algunos campos de texto no tienen ninguna etiqueta que identifique su finalidad (pantallas de Métricas y Propiedades y formularios de remesa, de envío masivo y de entidad). Los lectores de pantalla pueden no anunciar el nombre del campo cuando recibe el foco.",
                    desc2: "Motivo: los desplegables los genera un componente de la biblioteca común mencionada. Está previsto corregir estos campos antes de la próxima revisión.",
                },
            },
            preparacio: {
                title: "Preparación de la presente declaración",
                elaborat: "Esta declaración se ha elaborado mediante autoevaluación realizada por el equipo de desarrollo utilizando la herramienta automatizada: Rastreador Web del Observatorio de Accesibilidad Web.",
                darreraRevisio: "Última revisión: 26/10/2026",
                properaRevisio: "Próxima revisión programada: 26/10/2027",
                norma: "Norma de referencia: UNE-EN 301549:2022, niveles A y AA",
                mostra: "Muestra evaluada: 32 páginas de la aplicación, con los roles de superadministrador, administrador de entidad y usuario",
                resultatTitle: "Resultado",
                puntuacioLabel: "Puntuación media del sitio web",
                puntuacioVal: "8.62",
                nivellLabel: "Nivel de adecuación estimado",
                nivellVal: "AA",
                situacioLabel: "Situación de cumplimiento estimada",
                situacioVal: "Parcialmente conforme",
                responsive: "El sitio web está diseñado para su visualización responsive, de manera que se visualiza de forma óptima en dispositivos tableta y móviles.",
            },
            contacte: {
                title: "Observaciones y datos de contacto",
                p1: "El Govern de les Illes Balears pretende continuar mejorando y ofrecer a los ciudadanos el mejor servicio posible. Podéis realizar comunicaciones sobre requisitos de accesibilidad (artículo 10.2.a) del RD 1112/2018, como por ejemplo:",
                li1: "Informar sobre cualquier posible incumplimiento por parte de este sitio web",
                li2: "Transmitir otras dificultades de acceso al contenido",
                li3: "Formular cualquier otra consulta o sugerencia de mejora relativa a la accesibilidad del sitio web",
                p2Part1: "A través del siguiente formulario de",
                p2LinkText: "contacto",
                p2Part2: "o llamando al teléfono 971177140. Puede presentar:",
                li4: "Una queja relativa al cumplimiento de los requisitos del RD 1112/2018, o",
                li5: "Una solicitud de información accesible relativa a:",
                li5a: "Contenidos que están excluidos del ámbito de aplicación del RD 1112/2018 según lo establecido en el artículo 3, apartado 4, o",
                li5b: "Contenidos que están exentos del cumplimiento de los requisitos de accesibilidad por imponer una carga desproporcionada.",
                p4Part1: "A través del siguiente procedimiento:",
                p4LinkText: "Peticiones de información accesible y quejas relativas a la accesibilidad de sitios web y aplicaciones móviles.",
            },
            procediment: {
                title: "Procedimiento de aplicación",
                p1: "El procedimiento de reclamación recogido en el artículo 13 del RD 1112/2018 entró en vigor el 20 de septiembre de 2020.",
                p2: "Si una vez realizada una solicitud de información accesible o una queja, esta ha sido desestimada, no se está de acuerdo con la decisión adoptada, o la respuesta no cumple los requisitos contemplados en el artículo 12.5, la persona interesada podrá iniciar una reclamación. Igualmente, se podrá iniciar una reclamación en el caso de que haya transcurrido el plazo de veinte días hábiles sin haber obtenido respuesta.",
                p3Part1: "La reclamación puede ser presentada a través del procedimiento",
                p3LinkText: "Reclamaciones relativas a la accesibilidad de sitios web y aplicaciones móviles",
            },
            opcional: {
                title: "Contenido opcional",
                mesures: "Medidas de accesibilidad adicionales implementadas: estructura de encabezados revisada (un único encabezado principal H1 por pantalla y sin saltos de nivel), entradas del menú lateral y opciones de los menús desplegables marcadas como elementos de lista, enlaces al mapa del sitio y a la declaración de accesibilidad en todas las pantallas, identificación del idioma de la página y corrección de bloques de texto de más de 150 caracteres sin marcado de texto.",
                config: "Configuración técnica recomendada: navegadores actualizados (Chrome, Firefox, Edge, Safari en sus dos últimas versiones), resolución mínima de 1280x720 píxeles, y soporte de zoom hasta 200% sin pérdida de contenido o funcionalidad.",
                recursos: "Recursos de interés: Guía de accesibilidad web del W3C (https://www.w3.org/WAI/), validadores automáticos de accesibilidad (https://achecker.ca/), y documentación oficial del Real Decreto 1112/2018.",
            },
        },
    },
    component: {
        AppFormFieldReference: {
            mostrarTots: 'Mostrar todos...',
        },
        HeaderThemeSelector: {
            light: 'Claro',
            system: 'Sistema',
            dark: 'Oscuro',
        },
        HeaderLanguageSelector: {
            languages: {
                ca: 'Catalán',
                es: 'Castellano',
            },
        },
        Offline: {
            message: 'Sin conexión con el servidor',
            retry: 'Volver a intentar',
        },
        AclPermissionManager: {
            title: 'Permisos',
            resourceTitle: 'Permiso',
        },
        RoleSelector: {
            role: {
                NOT_SUPER: 'Superadministrador',
                NOT_ADMIN: 'Administrador Entitat',
                NOT_ADMIN_LECTURA: "Administrador (lectura)",
                NOT_ORGAN: 'Administrador de órgano',
                NOT_APL: 'Aplicación',
                tothom: 'Usuario',
            },
        },
        PermissionGrid: {
            popupTitle: 'Permiso',
            tipus: 'Tipo',
            grantedAuthority: {
                user: 'Usuario',
                role: 'Rol',
            },
        },
        GridToolbarButton: {
            add: 'Añadir',
            refresh: 'Refrescar',
        },
        UserProfile: {
            perfil: "Mi perfil",
            auto: "Automático",
            dades: 'Datos',
            rols: 'Roles',
            correu: 'Notificaciones por correo',
            general: 'Configuración general',
            tema: 'Apariencia',
        },
        UserLastConection: {
            lastConnection: "Fecha y hora de la última conexión del usuario",
            darreraConnexio: "Última conexión:",
        },
        SwitchInterface: {
            classica: 'Interfície clásica',
        },
        FormDropzoneField: {
            arrosegar:  "Arrastra el fichero aquí",
            amollar: "Suelta el fichero ahora ...",
            validacio: "El archivo no es válido",
        },
        ButtonDetailExpandColapse: {
            expandAll: "Expandir todo",
            collapseAll: "Contraer todo",
        },
        Dir3SearchInput: {
            search: "Buscar",
            dialog: {
                title: "Consulta de administraciones públicas a DIR3",
                netejar: "Limpiar",
                noCif: "Sin CIF",
                noSir: "Sin SIR",
                viaValib: "Vía VALIB",
            }
        },
    },
    hook: {
        useDataGrid: {
            treeData: {
                collapseAll: 'Contraer todo',
                expandAll: 'Expandir todo',
            },
        },
    },
    utils: {
        estatConfig: {
            ESTAT_ENUM_MAP: {
                PENDENT: "Pendiente",
                ENVIADA: "Enviada",
                REGISTRADA: "Registrada",
                FINALITZADA: "Finalizada",
                PROCESSADA: "Procesada",
                EXPIRADA: "Expirada",
                NOTIFICADA: "Notificada",
                REBUTJADA: "Rechazada",
                ENVIAT_SIR: "Enviada SIR",
                ENVIADA_AMB_ERRORS: "Enviada con errores",
                FINALITZADA_AMB_ERRORS: "Finalizada con errores",
                ENVIANT: "Enviando",
                OFICI_ACCEPTAT: "Oficio aceptado",
                REBUTJADA_SIR: "Rechazada SIR",
                ANULADA: "Anulada",
            },
            NOTIFICACIO_REGISTRE_ESTAT_ENUM_MAP: {
                VALID: "Válido",
                RESERVA: "Reserva",
                PENDENT: "Pendiente",
                OFICI_EXTERN: "Oficio externo",
                OFICI_INTERN: "Oficio interno",
                OFICI_ACCEPTAT: "Oficio aceptado",
                DISTRIBUIT: "Distribuido",
                ANULAT: "Anulado",
                RECTIFICAT: "Rectificado",
                REBUTJAT: "Rechazado",
                REENVIAT: "Reenviando",
                DISTRIBUINT: "Distribuyendo",
                OFICI_SIR: "Oficio SIR",
                ENVIAT_NOTIFICAR: "Enviado notificar",
            },
            ENVIAMENT_ESTAT_MAP: {
                NOTIB_PENDENT: "Pendiente de enviar",
                NOTIB_ENVIADA: "Enviada",
                ABSENT: "Ausente",
                ADRESA_INCORRECTA: "Dirección incorrecta",
                DESCONEGUT: "Desconocido",
                ENVIADA_CI: "Enviado en el centro de impresión",
                ENVIADA_DEH: "Enviado a la DEH",
                ENVIAMENT_PROGRAMAT: "Envío programado",
                ENTREGADA_OP: "Entregada al operador postal",
                ERROR_ENTREGA: "Error en el envío",
                EXPIRADA: "Expirada",
                EXTRAVIADA: "Extraviada",
                MORT: "Leído",
                LLEGIDA: "Muerto",
                NOTIFICADA: "Notificada",
                PENDENT: "Pendiente",
                PENDENT_ENVIAMENT: "Pendiente de enviar",
                PENDENT_SEU: "Pendiente de comparecencia",
                PENDENT_CIE: "Pendiente de entrega a CIE",
                PENDENT_DEH: "Pendiente de entrega a DEH",
                REBUTJADA: "Rechazada",
                SENSE_INFORMACIO: "Sin información",
                FINALITZADA: "Anulada",
                ENVIADA: "Enviada SIR",
                REGISTRADA: "Enviada con errores",
                PROCESSADA: "Finalizada con errores",
                ANULADA: "Registrada",
                ENVIAT_SIR: "Enviada",
                ENVIADA_AMB_ERRORS: "Finalizado",
                FINALITZADA_AMB_ERRORS: "Procesado",
            },
            CIE_ESTAT_MAP: {
                ENVIADO_CI: "Entregada al centro de impresión",
                ENTREGADO_OP: "Entregada al operador operador postal",
                CANCELADO: "Cancelado",
                ERROR: "Error",
                EXTRAVIADA: "Extraviada",
                SIN_INFORMACION: "Sin información",
                REHUSADA: "Rehusada",
                AUSENTE: "Ausente",
                NOTIFICADA: "Notificada",
                DESCONOCIDO: "Desconocido",
                DIRECCION_INCORRECTA: "Dirección incorrecta",
                FALLECIDO: "Fallecido",
                DEVUELTO: "Devuelto"
            }
        },
    },
    comu: {
        netejarFiltre: 'Limpiar filtro',
        filtrar: 'Filtrar',
        obrirFiltreAvançat: 'Abrir filtro avanzado',
        tancarFiltreAvançat: 'Cerrar filtro avanzado',
        neteja: 'Limpia',
        avancat: 'Avanzado',
        basic: 'Básico',
        filtresAplicats_one: '{{count}} filtro aplicado',
        filtresAplicats_other: '{{count}} filtros aplicados',
        guardar: 'Guarda',
        cancelar: 'Cancela',
        organGestorNoVigent: 'Órgano no vigente',
    },
};

export default translationEs;
