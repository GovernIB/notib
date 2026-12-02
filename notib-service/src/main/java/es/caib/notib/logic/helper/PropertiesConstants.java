package es.caib.notib.logic.helper;

public class PropertiesConstants {

	// 1. Enviament de notificacions pendents al registre y notific@
    public static final String REGISTRAR_ENVIAMENTS_PENDENTS_RATE = "es.caib.notib.tasca.registre.enviaments.periode";
    public static final String REGISTRAR_ENVIAMENTS_PENDENTS_INITIAL_DELAY = "es.caib.notib.tasca.registre.enviaments.retard.inicial";

    // 2. Enviament de notificacions registrades a Notific@
    public static final String NOTIFICA_ENVIAMENTS_REGISTRATS_RATE = "es.caib.notib.tasca.notifica.enviaments.periode";
    public static final String NOTIFICA_ENVIAMENTS_REGISTRATS_INITIAL_DELAY = "es.caib.notib.tasca.notifica.enviaments.retard.inicial";

    // 3. Actualització de l'estat dels enviaments amb l'estat de Notific@
    public static final String ENVIAMENT_REFRESCAR_ESTAT_PENDENTS_RATE = "es.caib.notib.tasca.enviament.actualitzacio.estat.periode";
    public static final String ENVIAMENT_REFRESCAR_ESTAT_PENDENTS_INITIAL_DELAY = "es.caib.notib.tasca.enviament.actualitzacio.estat.retard.inicial";

    // 4. Actualització de l'estat dels enviaments amb l'estat de enviat_sir
    public static final String ENVIAMENT_REFRESCAR_ESTAT_ENVIAT_SIR_RATE = "es.caib.notib.tasca.enviament.actualitzacio.estat.registre.periode";
    public static final String ENVIAMENT_REFRESCAR_ESTAT_ENVIAT_SIR_INITIAL_DELAY = "es.caib.notib.tasca.enviament.actualitzacio.estat.registre.retard.inicial";

    // 5. Actualització dels procediments a partir de la informació de Rolsac
    public static final String ACTUALITZAR_PROCEDIMENTS_CRON = "es.caib.notib.actualitzacio.procediments.cron";

    // 6. Refrescar notificacions expirades
    public static final String REFRESCAR_NOTIFICACIONS_EXPIRADES_CRON = "es.caib.notib.refrescar.notificacions.expirades.cron";

    // 7. Callback de client
    public static final String PROCESSAR_PENDENTS_RATE = "es.caib.notib.tasca.callback.pendents.periode";
    public static final String PROCESSAR_PENDENTS_INITIAL_DELAY = "es.caib.notib.tasca.callback.pendents.retard.inicial";

    // 8. Consulta certificació notificacions DEH finalitzades
    public static final String ENVIAMENT_DEH_REFRESCAR_CERT_PENDENTS_RATE = "es.caib.notib.tasca.enviament.deh.actualitzacio.certificacio.periode";
    public static final String ENVIAMENT_DEH_REFRESCAR_CERT_PENDENTS_INITIAL_DELAY = "es.caib.notib.tasca.enviament.deh.actualitzacio.certificacio.retard.inicial";

    // 9. Consulta certificació notificacions CIE finalitzades
    public static final String ENVIAMENT_CIE_REFRESCAR_CERT_PENDENTS_RATE = "es.caib.notib.tasca.enviament.cie.actualitzacio.certificacio.periode";
    public static final String ENVIAMENT_CIE_REFRESCAR_CERT_PENDENTS_INITIAL_DELAY = "es.caib.notib.tasca.enviament.cie.actualitzacio.certificacio.retard.inicial";

    // 10. Actualització dels serveis a partir de la informació de Rolsac
    public static final String ACTUALITZAR_SERVEIS_CRON = "es.caib.notib.actualitzacio.serveis.cron";

    // 11. Consulta de canvis en l'organigrama
    public static final String CONSULTA_CANVIS_ORGANIGRAMA = "es.caib.notib.organs.consulta.canvis";

    public static final String ACTUALITZAR_ESTAT_ORGANS = "es.caib.notib.actualitzar.estat.organs";

    public static final String MONITOR_INTEGRACIONS_ELIMINAR_PERIODE_EXECUCIO = "es.caib.notib.monitor.integracions.eliminar.periode";
    public static final String MONITOR_INTEGRACIONS_ELIMINAR_ANTERIORS_DIES = "es.caib.notib.monitor.integracions.eliminar.anterior.dies";

    public static final String CODI_ENTORN = "es.caib.notib.codi.entorn";

    public static final String SCHEDULLED_MULTITHREAD = "es.caib.notib.multithread";

    public static final String COMPRIMIR_DOCUMENTS_ANTICS = "es.caib.notib.comprimir.documents.antics.periode";
    public static final String COMPRIMIR_DOCUMENTS_ANTICS_LLINDAR = "es.caib.notib.plugin.gesdoc.document.llindar.dies.comprimir";

    public static final String EVICT_CACHE_PAISOS_PROVINCIES = "es.caib.notib.cache.paisos.provincies";
    public static final String GENERAR_DADES_EXPLOTACIO_CRON = "es.caib.notib.generar.dades.explotacio.cron";
    public static final String ENVIAR_CORREUS_AGRUPATS_CRON = "es.caib.notib.enviar.correus.agrupats.cron";

	public static final String EXCEPCIONS_RETENCIO_DIES = "es.caib.notib.excepcions.retencio.dies";
	public static final String EXCEPCIONS_NETEJA_CRON = "es.caib.notib.excepcions.neteja.cron";
	public static final String EXCEPCIONS_DEDUP_MINUTS = "es.caib.notib.excepcions.dedup.minuts";

	public static final String AVISOS_CADUCITAT_CRON = "es.caib.notib.plugin.comanda.avisos.cie.caducat.cron";
	public static final String AVISOS_CADUCITAT_DIES = "es.caib.notib.plugin.comanda.avisos.cie.caducat.dies";

	public static final String NATEJAR_APLICACIONS_ESTADISTICA_CRON = "es.caib.notib.plugin.netejar.aplicacions.estadistica.cron";
}
