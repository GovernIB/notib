/**
 *
 */
package es.caib.notib.logic.service;

import com.codahale.metrics.json.MetricsModule;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.common.base.Strings;
import es.caib.notib.client.domini.Idioma;
import es.caib.notib.client.domini.NumElementsPaginaDefecte;
import es.caib.notib.logic.cacheable.CacheBridge;
import es.caib.notib.logic.cacheable.PermisosCacheable;
import es.caib.notib.logic.cacheable.ProcSerCacheable;
import es.caib.notib.logic.config.SchedulingConfig;
import es.caib.notib.logic.helper.CacheHelper;
import es.caib.notib.logic.helper.ConfigHelper;
import es.caib.notib.logic.helper.ConversioTipusHelper;
import es.caib.notib.logic.helper.ExcepcioLogHelper;
import es.caib.notib.logic.helper.MessageHelper;
import es.caib.notib.logic.helper.MetricsHelper;
import es.caib.notib.logic.helper.PaginacioHelper;
import es.caib.notib.logic.intf.dto.AplicacioApiVersio;
import es.caib.notib.logic.intf.dto.ArxiuDto;
import es.caib.notib.logic.intf.dto.ExcepcioLogDto;
import es.caib.notib.logic.intf.dto.MonitorAplicacioDto;
import es.caib.notib.logic.intf.dto.PaginaDto;
import es.caib.notib.logic.intf.dto.PaginacioParamsDto;
import es.caib.notib.logic.intf.dto.ProcessosInicialsEnum;
import es.caib.notib.logic.intf.dto.UsuariDto;
import es.caib.notib.logic.intf.exception.NotFoundException;
import es.caib.notib.logic.intf.model.MonitorAplicacioResource;
import es.caib.notib.logic.intf.service.AplicacioService;
import es.caib.notib.logic.objectes.LoggingTipus;
import es.caib.notib.logic.utils.NotibLogger;
import es.caib.notib.persist.entity.UsuariEntity;
import es.caib.notib.persist.repository.AplicacioRepository;
import es.caib.notib.persist.repository.MonitorAplicacioRepository;
import es.caib.notib.persist.repository.ProcessosInicialsRepository;
import es.caib.notib.persist.repository.UsuariRepository;
import es.caib.notib.persist.repository.acl.AclSidRepository;
import es.caib.notib.persist.resourceentity.MonitorAplicacioResourceEntity;
import es.caib.notib.persist.resourcerepository.MonitorAplicacioResourceRepository;
import es.caib.notib.persist.resourcerepository.AplicacioResourceRepository;
import es.caib.notib.plugin.SistemaExternException;
import es.caib.notib.plugin.usuari.DadesUsuari;
import io.micrometer.core.instrument.Measurement;
import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tag;
import io.micrometer.core.instrument.distribution.HistogramSnapshot;
import io.micrometer.core.instrument.distribution.ValueAtPercentile;
import jdk.jfr.Recording;
import jdk.jfr.consumer.RecordedEvent;
import jdk.jfr.consumer.RecordingFile;
import lombok.extern.slf4j.Slf4j;
import org.apache.activemq.broker.BrokerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.TimeUnit;
import java.util.stream.Collectors;

/**
 * Implementació dels mètodes per a gestionar la versió de l'aplicació.
 *
 * @author Limit Tecnologies <limit@limit.es>
 */
@Slf4j
@Service
public class AplicacioServiceImpl implements AplicacioService {


	@Autowired
	private UsuariRepository usuariRepository;
	@Autowired
	private AplicacioRepository aplicacioRepository;
	@Autowired
	private AplicacioResourceRepository aplicacioResourceRepository;
	@Autowired
	private MonitorAplicacioRepository monitorAplicacioRepository;
	@Autowired
	private MonitorAplicacioResourceRepository monitorAplicacioResourceRepository;
	@Autowired
	private AclSidRepository aclSidRepository;
	@Autowired
	private ProcessosInicialsRepository processosInicialsRepository;
	@Autowired
	private CacheHelper cacheHelper;
	@Autowired
	private CacheBridge cacheBridge;
	@Autowired
	private PermisosCacheable permisosCacheable;
	@Autowired
	private ProcSerCacheable procedimentsCacheable;
	@Autowired
	private ConversioTipusHelper conversioTipusHelper;
	@Autowired
	private ExcepcioLogHelper excepcioLogHelper;
	@Autowired
	private MetricsHelper metricsHelper;
	@Autowired
	private ConfigHelper configHelper;
	@Autowired
	private MessageHelper messageHelper;
	@Autowired
	private SchedulingConfig schedulingConfig;
	@Autowired
	private Optional<BrokerService> brokerService;
	@Autowired
	private PaginacioHelper paginacioHelper;

    @Autowired
    private MeterRegistry meterRegistry;

	private static boolean isRecording;
	private static Recording recording;

	public void restartSmBroker() throws Exception {

		brokerService.ifPresentOrElse(broker -> {
			try {
				broker.stop();
				broker.start(true);
			} catch (Exception ex) {
				ex.printStackTrace();
			}
		}, () -> { throw new RuntimeException("S'esta usant un boker remot. Cal desactivar el profile \"remoteBroker\" per usar el boker local");});
	}


	@Override
	public void actualitzarEntitatThreadLocal(String entitatCodi) {
		ConfigHelper.setEntitatCodi(entitatCodi);
	}

	@Transactional
	@Override
	public void processarAutenticacioUsuari() {

		var timer = metricsHelper.iniciMetrica();
		try {
			var auth = SecurityContextHolder.getContext().getAuthentication();
			NotibLogger.getInstance().info("[AplicacioService] Processant autenticació (usuariCodi=" + auth.getName() + ")", log, LoggingTipus.USUARIS);
			var usuari = usuariRepository.findById(auth.getName()).orElse(null);
			if (usuari == null) {
				crearUsuari(auth.getName());
				permisosCacheable.clearAuthenticationPermissionsCaches(auth);
				procedimentsCacheable.clearAuthenticationProcedimentsCaches(auth);
				return;
			}
			if (usuari.getIdioma() == null) {
				usuari.setIdioma(Idioma.CA.name().toLowerCase());
			}
			NotibLogger.getInstance().info("[AplicacioService] Consultant plugin de dades d'usuari (usuariCodi=" + auth.getName() + ")", log, LoggingTipus.USUARIS);
			var dadesUsuari = cacheBridge.findUsuariAmbCodi(auth.getName());
			if (dadesUsuari.getNomSencer() != null) {
				usuari.update(dadesUsuari.getNomSencer(), dadesUsuari.getNif(), dadesUsuari.getEmail());
			} else {
				usuari.update(dadesUsuari.getNom(), dadesUsuari.getLlinatges(), dadesUsuari.getNif(), dadesUsuari.getEmail());
			}
			cacheHelper.evictUsuariByCodi(usuari.getCodi());
			permisosCacheable.clearAuthenticationPermissionsCaches(auth);
			procedimentsCacheable.clearAuthenticationProcedimentsCaches(auth);
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Override
	public boolean existeixUsuariNotib(String codi) {
		return usuariRepository.findByCodi(codi) != null;
	}

	@Override
	public boolean existeixUsuariSeycon(String codi) {
		return cacheBridge.findUsuariAmbCodi(codi) != null;
	}

	@Transactional
	@Override
	public void crearUsuari(String codi) {

		log.debug("Consultant plugin de dades d'usuari (usuariCodi=" + codi + ")");
		var dadesUsuari = cacheBridge.findUsuariAmbCodi(codi);
		var idioma = configHelper.getConfig("es.caib.notib.default.user.language");
		if (dadesUsuari == null) {
			throw new NotFoundException(codi, DadesUsuari.class);
		}
		idioma = Strings.isNullOrEmpty(idioma) ? "ca" : idioma;
		var u = UsuariEntity.builder().codi(dadesUsuari.getCodi()).email(dadesUsuari.getEmail()).idioma(idioma).nom(dadesUsuari.getNom())
				.llinatges(dadesUsuari.getLlinatges()).nomSencer(dadesUsuari.getNomSencer()).build();
		usuariRepository.save(u);
	}

	@Transactional
	@Override
	public UsuariDto updateUsuariActual(UsuariDto dto) {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Actualitzant configuració de usuari actual");
			var usuari = usuariRepository.findById(dto.getCodi()).orElseThrow();
			var idioma = Strings.isNullOrEmpty(dto.getIdioma()) ? "ca" : dto.getIdioma();
			var usr = UsuariEntity.builder()
					.rebreEmailsNotificacio(dto.getRebreEmailsNotificacio())
					.emailAlt(dto.getEmailAlt())
					.rebreEmailsNotificacioCreats(dto.getRebreEmailsNotificacioCreats())
					.rebreEmailsAgrupats(dto.getRebreEmailsAgrupats())
					.idioma(idioma)
					.numElementsPaginaDefecte(dto.getNumElementsPaginaDefecte().name())
					.entitatDefecte(dto.getEntitatDefecte())
					.organDefecte(dto.getOrganDefecte())
					.procedimentDefecte(dto.getProcedimentDefecte())
					.build();
			usuari.update(usr);
			cacheHelper.evictUsuariByCodi(usuari.getCodi());
			return toUsuariDtoAmbRols(usuari);
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Transactional
	@Override
	public void updateRolUsuariActual(String rol) {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Actualitzant úlrim rol de usuari actual");
			var auth = SecurityContextHolder.getContext().getAuthentication();
			var usuari = usuariRepository.findById(auth.getName()).orElseThrow();
			usuari.updateUltimRol(rol);
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Transactional
	@Override
	public void updateEntitatUsuariActual(Long entitat) {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Actualitzant úlrim rol de usuari actual");
			var auth = SecurityContextHolder.getContext().getAuthentication();
			var usuari = usuariRepository.findById(auth.getName()).orElseThrow();
			usuari.updateUltimaEntitat(entitat);
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

    @Override
    public String getBaseUrl() {
        return configHelper.getConfig("es.caib.notib.app.base.url");
    }


    @Override
	public UsuariDto getUsuariActual() {

		var timer = metricsHelper.iniciMetrica();
		try {
			var auth = SecurityContextHolder.getContext().getAuthentication();
			log.debug("Obtenint usuari actual");
			return auth != null ? toUsuariDtoAmbRols(cacheHelper.findUsuariByCodi(auth.getName())) : null;
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Transactional(readOnly = true)
	@Override
	public String getIdiomaUsuariActual() {

		var timer = metricsHelper.iniciMetrica();
		try {
			var auth = SecurityContextHolder.getContext().getAuthentication();
			log.debug("Error buscant l'usuarObtenint usuari actual");
			return auth != null ? usuariRepository.getIdiomaUsuari(auth.getName()) : null;
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}


	@Transactional(readOnly = true)
	@Override
	public List<String> findRolsUsuariAmbCodi(String codi) {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Obtenint els rols de l'usuari amb codi (codi=" + codi + ")");
			return cacheHelper.findRolsUsuariAmbCodi(codi);
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

    @Transactional(readOnly = true)
    @Override
    public boolean usuariHasRol(String codi, String rol) {

        var timer = metricsHelper.iniciMetrica();
        try {
            NotibLogger.getInstance().info("Comprovant si l'usuari amb codi (codi=" + codi + ") te el rol " + rol, log, LoggingTipus.USUARIS);
            var rols = cacheHelper.findRolsUsuariAmbCodi(codi);
            return rols != null && rols.contains(rol);
        } finally {
            metricsHelper.fiMetrica(timer);
        }
    }

	@Transactional(readOnly = true)
	@Override
	public List<String> findRolsUsuariActual() {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Obtenint els rols de l'usuari actual");
			var auth = SecurityContextHolder.getContext().getAuthentication();
			return cacheHelper.findRolsUsuariAmbCodi(auth.getName());
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Transactional(readOnly = true)
	@Override
	public UsuariDto findUsuariAmbCodi(String codi) {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Obtenint usuari amb codi (codi=" + codi + ")");
			return conversioTipusHelper.convertir(usuariRepository.findById(codi).orElse(null), UsuariDto.class);
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Transactional(readOnly = true)
	@Override
	public List<UsuariDto> findUsuariAmbText(String text) {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Consultant usuaris amb text (text=" + text + ")");
			return conversioTipusHelper.convertirList(usuariRepository.findByText(text), UsuariDto.class);
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Override
	public void excepcioSave(Throwable exception) {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Emmagatzemant excepció (exception=" + exception + ")");
			excepcioLogHelper.addExcepcio("/aplicacioService/excepcioSave", exception);
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Override
	public ExcepcioLogDto excepcioFindOne(Long index) {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Consulta d'una excepció (index=" + index + ")");
			return excepcioLogHelper.findAll().get(index.intValue());
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Override
	public List<ExcepcioLogDto> excepcioFindAll() {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Consulta de les excepcions disponibles");
			return excepcioLogHelper.findAll();
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Override
	public List<String> permisosFindRolsDistinctAll() {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.info("Consulta dels rols definits a les ACLs");
			return aclSidRepository.findSidByPrincipalFalse();
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Override
	public String propertyGetByEntitat(String property, String defaultValue) {

		var value = configHelper.getConfig(property);
		return Strings.isNullOrEmpty(value) ? defaultValue : value;
	}

	@Override
	public String propertyGetByEntitat(String property) {
		return configHelper.getConfig(property);
	}

	@Override
	@Cacheable(value = "propietat", key = "#property")
	public String propertyGet(String property) {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Consulta del valor de la property (property=" + property + ")");
			return configHelper.getConfig(property);
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Override
	public String propertyGet(String property, String defaultValue) {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Consulta del valor de la property (property=" + property + ", default=" + defaultValue + ")");
			var propertyValue = configHelper.getConfig(property);
			return propertyValue == null || propertyValue.trim().isEmpty() ? defaultValue : propertyValue;
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

	@Override
	public String getMetrics() {

		var timer = metricsHelper.iniciMetrica();
		try {
			log.debug("Consultant les mètriques de l'aplicació");
			var mapper = new ObjectMapper();
			mapper.registerModule(new MetricsModule(TimeUnit.SECONDS, TimeUnit.MILLISECONDS, false));
			return mapper.writeValueAsString(metricsHelper.getMetricRegistry());
		} catch (Exception ex) {
			log.error("Error al generar les mètriques de l'aplicació", ex);
			return "ERR";
		} finally {
			metricsHelper.fiMetrica(timer);
		}
	}

    @Override
	public String getAppVersion() {
		return CacheHelper.getAppVersion();
	}

	@Override
	public void setAppVersion(String appVersion) {
		CacheHelper.setAppVersion(appVersion);
	}

	private UsuariDto toUsuariDtoAmbRols(UsuariEntity usuari) {

		if (usuari == null) {
			return null;
		}
		var dto = conversioTipusHelper.convertir(usuari, UsuariDto.class);
		var auth = SecurityContextHolder.getContext().getAuthentication();
		if (auth.getAuthorities() == null || auth.getAuthorities().isEmpty()) {
			return dto;
		}
		var rols = usuariRepository.getNotibRolsDisponibles(auth.getName());
		var rolsAplicacio = List.of("NOT_SUPER", "NOT_ADMIN", "NOT_CARPETA", "NOT_APL");
		rols.addAll(rolsAplicacio);
		rols.retainAll(auth.getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList()));
		dto.setRols(rols.toArray(String[]::new));
		return dto;
	}

	public String getMissatgeErrorAccesAdmin() {
		return messageHelper.getMessage("error.acces.administrador.excepcio");
	}

	@Override
	public void restartSchedulledTasks() {
		schedulingConfig.restartSchedulledTasks();
	}

	@Override
	public void propagateDbProperties() {
		configHelper.reloadDbProperties();
	}


	// PROCESSOS INICIALS
	@Override
	@Transactional(readOnly = true, propagation = Propagation.REQUIRES_NEW)
	public List<ProcessosInicialsEnum> getProcessosInicialsPendents() {

		List<ProcessosInicialsEnum> processosInicials = new ArrayList<>();
		var processos = processosInicialsRepository.findProcesosInicialsEntityByInitTrue();
		if (processos != null) {
			processosInicials = processos.stream().map(p -> p.getCodi()).collect(Collectors.toList());
		}
		return processosInicials;
	}

	@Override
	@Transactional(propagation = Propagation.REQUIRES_NEW)
	public void updateProcesInicialExecutat(ProcessosInicialsEnum proces) {
		processosInicialsRepository.updateInit(proces, false);
	}

	@Override
	public Integer getNumElementsPaginaDefecte() {
		try {
			var auth = SecurityContextHolder.getContext().getAuthentication();
			return NumElementsPaginaDefecte.valueOf(usuariRepository.getNumElementsPaginaDefecte(auth.getName())).getElements();
		} catch (Exception ex) {
			//log.error("Error obtinguent el número d'elements per pàgina per defecte");
			return 10;
		}
	}

	@Override
	public boolean startRecording() {

		recording = new Recording();
		Map<String, String> settings = new HashMap<>();
		settings.put("jdk.ObjectAllocationInNewTLAB#enabled", "true");
		settings.put("jdk.ObjectAllocationOutsideTLAB#enabled", "true");
		settings.put("jdk.GarbageCollection#enabled", "true");
		recording.setSettings(settings);
		recording.setName("WebAppRecording");
		recording.start();
		isRecording = true;
		return isRecording;
	}

	@Override
	public boolean stopRecording() throws Exception {

		if (recording == null) {
			return false;
		}
		var path = getRecordingPath();
		recording.stop();
		recording.dump(path);
		recording = null;
		isRecording = false;
		return isRecording;
	}

	@Override
	public String analyzeRecording() throws IOException {

		var path = getRecordingPath();
		var analysis = new StringBuilder();
		try (RecordingFile recordingFile = new RecordingFile(path)) {
			while (recordingFile.hasMoreEvents()) {
				var event = recordingFile.readEvent();
				analysis.append(formatEvent(event));
			}
		}
		return analysis.toString();
	}

	@Override
	public ArxiuDto getRecordingFile() throws Exception {

		var recordingPath = getRecordingPath();
		if (!Files.exists(recordingPath)) {
			throw new SistemaExternException("No s'ha trobat l'arxiu de recording");
		}

		try (var output = new ByteArrayOutputStream()) {
			output.write(Files.readAllBytes(recordingPath));
			return new ArxiuDto("recording.jfr", null, output.toByteArray(), output.size());
		}
	}

	@Override
	public boolean isRecording() {
		return isRecording;
	}

	private Path getRecordingPath() {

		var baseDir = configHelper.getConfig("es.caib.notib.plugin.gesdoc.filesystem.base.dir");
		baseDir = baseDir.endsWith("/") ? baseDir + "tmp/" : baseDir + "/tmp/";
		return Paths.get(baseDir + "recording.jfr");
	}

    @Override
    public String getMetriques() throws Exception {
        List<Map<String, Object>> metricsList = new ArrayList<>();
        for (Meter meter : meterRegistry.getMeters()) {
            Map<String, Object> metricMap = new LinkedHashMap<>();
            metricMap.put("name", meter.getId().getName());

            Map<String, String> tags = new HashMap<>();
            for (Tag tag : meter.getId().getTags()) {
                tags.put(tag.getKey(), tag.getValue());
            }
            metricMap.put("tags", tags);


            // Estructura segons tipus de mètrica
            if (meter instanceof io.micrometer.core.instrument.Timer) {
                io.micrometer.core.instrument.Timer timer = (io.micrometer.core.instrument.Timer) meter;
                HistogramSnapshot snapshot = timer.takeSnapshot();

                // Helpers per percentils
                Map<Double, Double> percentilesMs = new HashMap<>();
                for (ValueAtPercentile v : snapshot.percentileValues()) {
                    percentilesMs.put(v.percentile(), v.value(TimeUnit.MILLISECONDS));
                }
                double p50 = percentilesMs.getOrDefault(0.5, Double.NaN);
                double p75 = percentilesMs.getOrDefault(0.75, Double.NaN);
                double p95 = percentilesMs.getOrDefault(0.95, Double.NaN);
                double p98 = percentilesMs.getOrDefault(0.98, Double.NaN);
                double p99 = percentilesMs.getOrDefault(0.99, Double.NaN);
                double p999 = percentilesMs.getOrDefault(0.999, Double.NaN);

                Map<String, Object> timerData = new LinkedHashMap<>();
                timerData.put("count", snapshot.count());
                timerData.put("duration_units", "milliseconds");
                timerData.put("max", snapshot.max(TimeUnit.MILLISECONDS));
                timerData.put("mean", snapshot.mean(TimeUnit.MILLISECONDS));
                timerData.put("p50", p50);
                timerData.put("p75", p75);
                timerData.put("p95", p95);
                timerData.put("p99", p99);
                timerData.put("rate_units", "calls/second");

                metricMap.put("type", "timer");
                metricMap.put("data", timerData);
            } else if (meter instanceof io.micrometer.core.instrument.Counter) {
                io.micrometer.core.instrument.Counter counter = (io.micrometer.core.instrument.Counter) meter;
                Map<String, Object> counterData = new LinkedHashMap<>();
                counterData.put("count", counter.count());

                metricMap.put("type", "counter");
                metricMap.put("data", counterData);
            } else {
                // Altres tipus de meters: retorn bàsic amb les seves mesures
                List<Map<String, Object>> measurements = new ArrayList<>();
                for (Measurement m : meter.measure()) {
                    measurements.add(Map.of(
                            "statistic", m.getStatistic().name(),
                            "value", m.getValue()
                    ));
                }
                metricMap.put("type", meter.getId().getType().name().toLowerCase());
                metricMap.put("data", Map.of("measurements", measurements));
            }

            metricsList.add(metricMap);
        }

        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(metricsList);
    }

	@Transactional
	@Override
	public void updateVersioApi(String usuariCodi, AplicacioApiVersio versio, String url) {

		if (Strings.isNullOrEmpty(usuariCodi)) {
			log.error("No s'ha actualitzat la versio de l'API, el codi de l'usuari es null. Versio: " + versio);
		}
		try {
			var aplicacio = aplicacioRepository.findByUsuariCodi(usuariCodi);
			aplicacio.updateDarreraVersio(versio);

			var estadistica = monitorAplicacioResourceRepository.findByAplicacioUsuariCodiAndUrlAndVersioApi(usuariCodi, url, versio);
			if (estadistica.isPresent()) {
				var entitat = estadistica.get();
				entitat.setNumCrides(entitat.getNumCrides() == null ? 1 : entitat.getNumCrides() + 1);
				monitorAplicacioResourceRepository.save(entitat);
				return;
			}
			var aplicacioResource = aplicacioResourceRepository.findByUsuariCodi(usuariCodi);
			var nova = new MonitorAplicacioResourceEntity();
			nova.setAplicacio(aplicacioResource);
			nova.setVersioApi(versio);
			nova.setUrl(url);
			nova.setNumCrides(1L);
			monitorAplicacioResourceRepository.save(nova);
		} catch (Exception ex) {
			log.error("Error actualitzant la versio de l'API emprada per l'aplicacio client: " + usuariCodi + " versio: " + versio, ex);
		}

	}

	@Override
	public PaginaDto<MonitorAplicacioDto> findMonitorAplicacions(MonitorAplicacioResource.MonitorAplicacioResourceFilter filtre, PaginacioParamsDto paginacioParams) {

		if (filtre.getCreatedDateFinal() != null) {
			Calendar cal = Calendar.getInstance();
			cal.setTime(filtre.getCreatedDateFinal());
			cal.set(Calendar.HOUR_OF_DAY, 23);
			cal.set(Calendar.MINUTE, 59);
			cal.set(Calendar.SECOND, 59);
			cal.set(Calendar.MILLISECOND, 999);
			filtre.setCreatedDateFinal(cal.getTime());
		}
		if (filtre.getLastModifiedDateFinal() != null) {
			Calendar cal = Calendar.getInstance();
			cal.setTime(filtre.getLastModifiedDateFinal());
			cal.set(Calendar.HOUR_OF_DAY, 23);
			cal.set(Calendar.MINUTE, 59);
			cal.set(Calendar.SECOND, 59);
			cal.set(Calendar.MILLISECOND, 999);
			filtre.setLastModifiedDateFinal(cal.getTime());
		}
		var params = paginacioHelper.toSpringDataPageable(paginacioParams);
		var aplicacions = monitorAplicacioRepository.findByFiltres(filtre, params);
		return paginacioHelper.toPaginaDto(aplicacions, MonitorAplicacioDto.class);
	}

	private String formatEvent(RecordedEvent event) {

		var sb = new StringBuilder();
		var eventType = event.getEventType().getName();
		sb.append("Event: ").append(eventType).append("\n");
		sb.append("Start Time: ").append(event.getStartTime()).append("\n");
		switch (eventType) {
			case "jdk.ObjectAllocationInNewTLAB":
			case "jdk.ObjectAllocationOutsideTLAB":
				long allocationSize = event.getLong("allocationSize");
				String objectClass = event.getClass("objectClass").getName();
				sb.append("Allocation Size: ").append(allocationSize).append(" bytes").append("\n");
				sb.append("Object Class: ").append(objectClass).append("\n");
				break;
			case "jdk.GarbageCollection":
				long gcId = event.getLong("gcId");
				String gcName = event.getString("name");
				long duration = event.getDuration().toNanos();
				sb.append("GC ID: ").append(gcId).append("\n");
				sb.append("GC Name: ").append(gcName).append("\n");
				sb.append("Duration: ").append(duration).append(" ns").append("\n");
				break;
			default:
				event.getFields().forEach(field -> {
					Object value = event.getValue(field.getName());
					sb.append(field.getName()).append(": ").append(value).append("\n");
				});
				break;
		}
		sb.append("\n");
		return sb.toString();
	}

}
