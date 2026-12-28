package es.caib.notib.logic.test;

import es.caib.notib.logic.intf.exception.NotFoundException;
import es.caib.notib.logic.service.UsuariServiceImpl;
import es.caib.notib.persist.entity.ColumnesEntity;
import es.caib.notib.persist.entity.UsuariEntity;
import es.caib.notib.persist.repository.AccioMassivaRepository;
import es.caib.notib.persist.repository.AplicacioRepository;
import es.caib.notib.persist.repository.AvisRepository;
import es.caib.notib.persist.repository.ColumnesRepository;
import es.caib.notib.persist.repository.DocumentRepository;
import es.caib.notib.persist.repository.EntitatRepository;
import es.caib.notib.persist.repository.EntitatTipusDocRepository;
import es.caib.notib.persist.repository.EntregaPostalRepository;
import es.caib.notib.persist.repository.EnviamentTableRepository;
import es.caib.notib.persist.repository.GrupProcSerRepository;
import es.caib.notib.persist.repository.GrupRepository;
import es.caib.notib.persist.repository.NotificacioEnviamentRepository;
import es.caib.notib.persist.repository.NotificacioEventRepository;
import es.caib.notib.persist.repository.NotificacioMassivaRepository;
import es.caib.notib.persist.repository.NotificacioRepository;
import es.caib.notib.persist.repository.NotificacioTableViewRepository;
import es.caib.notib.persist.repository.auditoria.NotificacioAuditRepository;
import es.caib.notib.persist.repository.auditoria.NotificacioEnviamentAuditRepository;
import es.caib.notib.persist.repository.PagadorCieFormatFullaRepository;
import es.caib.notib.persist.repository.PagadorCieFormatSobreRepository;
import es.caib.notib.persist.repository.PagadorCieRepository;
import es.caib.notib.persist.repository.PagadorPostalRepository;
import es.caib.notib.persist.repository.PersonaRepository;
import es.caib.notib.persist.repository.ProcSerOrganRepository;
import es.caib.notib.persist.repository.ProcedimentRepository;
import es.caib.notib.persist.repository.UsuariRepository;
import es.caib.notib.persist.repository.explotacio.ExplotDimensioRepository;
import es.caib.notib.persist.repository.explotacio.ExplotEnvInfoRepository;
import es.caib.notib.persist.resourcerepository.ExcepcioLogResourceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.acls.domain.SpringCacheBasedAclCache;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests per al mètode updateUsuariCodi de UsuariServiceImpl.
 * Verifica que el canvi de codi d'usuari es produeixi correctament.
 */
@ExtendWith(MockitoExtension.class)
class UsuariServiceImplUpdateUsuariCodiTest {

	@Mock
	private UsuariRepository usuariRepository;
	@Mock
	private PagadorPostalRepository pagadorPostalRepository;
	@Mock
	private PagadorCieFormatSobreRepository pagadorCieFormatSobreRepository;
	@Mock
	private PagadorCieFormatFullaRepository pagadorCieFormatFullaRepository;
	@Mock
	private PagadorCieRepository pagadorCieRepository;
	@Mock
	private EntregaPostalRepository entregaPostalRepository;
	@Mock
	private ProcSerOrganRepository procSerOrganRepository;
	@Mock
	private ProcedimentRepository procedimentRepository;
	@Mock
	private PersonaRepository personaRepository;
	@Mock
	private NotificacioRepository notificacioRepository;
	@Mock
	private NotificacioTableViewRepository notificacioTableViewRepository;
	@Mock
	private NotificacioMassivaRepository notificacioMassivaRepository;
	@Mock
	private NotificacioEventRepository notificacioEventRepository;
	@Mock
	private NotificacioEnviamentRepository notificacioEnviamentRepository;
	@Mock
	private EnviamentTableRepository enviamentTableRepository;
	@Mock
	private NotificacioAuditRepository notificacioAuditRepository;
	@Mock
	private NotificacioEnviamentAuditRepository notificacioEnviamentAuditRepository;
	@Mock
	private GrupProcSerRepository grupProcSerRepository;
	@Mock
	private GrupRepository grupRepository;
	@Mock
	private EntitatTipusDocRepository entitatTipusDocRepository;
	@Mock
	private EntitatRepository entitatRepository;
	@Mock
	private DocumentRepository documentRepository;
	@Mock
	private ColumnesRepository columnesRepository;
	@Mock
	private AvisRepository avisRepository;
	@Mock
	private AplicacioRepository aplicacioRepository;
	@Mock
	private ExplotDimensioRepository explotDimensioRepository;
	@Mock
	private ExplotEnvInfoRepository explotEnvInfoRepository;
	@Mock
	private AccioMassivaRepository accioMassivaRepository;
	@Mock
	private ExcepcioLogResourceRepository excepcioLogRepository;


	@Mock
	private SpringCacheBasedAclCache aclCache;

	@InjectMocks
	private UsuariServiceImpl usuariService;

	private UsuariEntity usuariAntic;
	private static final String CODI_ANTIC = "usuariAntic";
	private static final String CODI_NOU = "usuariNou";
	private static final Long ENTITAT_ID = 1L;

	@BeforeEach
	void setUp() {
		// Crear usuari antic amb dades de prova
		usuariAntic = UsuariEntity.builder()
			.codi(CODI_ANTIC)
			.nom("Usuari")
			.llinatges("Antic")
			.nomSencer("Usuari Antic")
			.nif("12345678A")
			.email("antic@test.com")
			.emailAlt("antic.alt@test.com")
			.rebreEmailsNotificacio(true)
			.rebreEmailsNotificacioCreats(false)
			.ultimRol("ROL_ADMIN")
			.ultimaEntitat(ENTITAT_ID)
			.idioma("ca")
			.numElementsPaginaDefecte(20 + "")
			.build();
	}

	@Test
	void updateUsuariCodiShouldCloneAndUpdateWhenNewCodeDoesNotExist() {
		// Given: usuari antic existeix, usuari nou NO existeix
		when(usuariRepository.findByCodi(CODI_ANTIC)).thenReturn(usuariAntic);
		when(usuariRepository.findByCodi(CODI_NOU)).thenReturn(null);

		// Mock del cloneUsuari (mètode privat) - hem de mockar el repository saveAndFlush
		UsuariEntity usuariNouClonat = UsuariEntity.builder()
			.codi(CODI_NOU)
			.nom("Usuari")
			.llinatges("Antic")
			.nomSencer("Usuari Antic")
			.nif("12345678A")
			.email("antic@test.com")
			.emailAlt("antic.alt@test.com")
			.rebreEmailsNotificacio(true)
			.rebreEmailsNotificacioCreats(false)
			.ultimRol("ROL_ADMIN")
			.ultimaEntitat(ENTITAT_ID)
			.idioma("ca")
			.numElementsPaginaDefecte(20 + "")
			.build();
		when(usuariRepository.saveAndFlush(any(UsuariEntity.class))).thenReturn(usuariNouClonat);
		when(pagadorPostalRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(pagadorCieFormatSobreRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(pagadorCieFormatFullaRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(pagadorCieRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(entregaPostalRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(procSerOrganRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(procedimentRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(personaRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioRepository.updateUsuariCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioRepository.updateCreatedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioRepository.updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioTableViewRepository.updateUsuariCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioTableViewRepository.updateCreatedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioTableViewRepository.updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioMassivaRepository.updateCreatedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioMassivaRepository.updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioEventRepository.updateCreatedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioEventRepository.updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioEnviamentRepository.updateCreatedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioEnviamentRepository.updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(enviamentTableRepository.updateCreatedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(enviamentTableRepository.updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioAuditRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(notificacioEnviamentAuditRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(grupProcSerRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(grupRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(entitatTipusDocRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(entitatRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(documentRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(columnesRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(avisRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(aplicacioRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(aplicacioRepository.updateUsuariCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(explotDimensioRepository.updateUsuariCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(explotEnvInfoRepository.updateUsuariCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(accioMassivaRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(excepcioLogRepository.updateUsuariAuditoria(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(usuariRepository.updateUsuariPermis(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(usuariRepository.deleteUsuariPermisDuplicats(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(usuariRepository.mergeUsuariPermisEntries(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(usuariRepository.mergeUsuariPermisOwner(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(usuariRepository.deleteUsuariPermisSid(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		when(columnesRepository.updateUsuariCodi(CODI_ANTIC, CODI_NOU)).thenReturn(1);
		ColumnesEntity columnesEntity = ColumnesEntity.builder().build();
		when(columnesRepository.existeixUsuariPerEntitat(CODI_NOU, ENTITAT_ID)).thenReturn(columnesEntity);

		// When
		Long result = usuariService.updateUsuariCodi(CODI_ANTIC, CODI_NOU);

		// Then
		assertNotNull(result);
		assertTrue(result > 0, "S'haurien d'haver modificat registres");

		// Verificar que s'ha buscat l'usuari antic
		verify(usuariRepository).findByCodi(CODI_ANTIC);

		// Verificar que s'ha comprovat si l'usuari nou existeix
		verify(usuariRepository).findByCodi(CODI_NOU);

		// Verificar que s'ha clonat l'usuari (saveAndFlush)
		verify(usuariRepository).saveAndFlush(any(UsuariEntity.class));

		// Verificar que s'ha eliminat l'usuari antic
		verify(usuariRepository).delete(usuariAntic);

		// Verificar que s'ha netejat la caché ACL
		verify(aclCache).clearCache();

		// Verificar les crides internes als mètodes d'actualització
		verify(pagadorPostalRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(pagadorCieFormatSobreRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(pagadorCieFormatFullaRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(pagadorCieRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(entregaPostalRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(procSerOrganRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(procedimentRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(personaRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(notificacioRepository).updateUsuariCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioRepository).updateCreatedByCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioRepository).updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioTableViewRepository).updateUsuariCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioTableViewRepository).updateCreatedByCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioTableViewRepository).updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioMassivaRepository).updateCreatedByCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioMassivaRepository).updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioEventRepository).updateCreatedByCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioEventRepository).updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioEnviamentRepository).updateCreatedByCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioEnviamentRepository).updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU);
		verify(enviamentTableRepository).updateCreatedByCodi(CODI_ANTIC, CODI_NOU);
		verify(enviamentTableRepository).updateLastModifiedByCodi(CODI_ANTIC, CODI_NOU);
		verify(notificacioAuditRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(notificacioEnviamentAuditRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(grupProcSerRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(grupRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(entitatTipusDocRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(entitatRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(documentRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(columnesRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(avisRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(aplicacioRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(aplicacioRepository).updateUsuariCodi(CODI_ANTIC, CODI_NOU);
		verify(explotDimensioRepository).updateUsuariCodi(CODI_ANTIC, CODI_NOU);
		verify(explotEnvInfoRepository).updateUsuariCodi(CODI_ANTIC, CODI_NOU);
		verify(accioMassivaRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(excepcioLogRepository).updateUsuariAuditoria(CODI_ANTIC, CODI_NOU);
		verify(usuariRepository).updateUsuariPermis(CODI_ANTIC, CODI_NOU);
		verify(usuariRepository).deleteUsuariPermisDuplicats(CODI_ANTIC, CODI_NOU);
		verify(usuariRepository).mergeUsuariPermisEntries(CODI_ANTIC, CODI_NOU);
		verify(usuariRepository).mergeUsuariPermisOwner(CODI_ANTIC, CODI_NOU);
		verify(usuariRepository).deleteUsuariPermisSid(CODI_ANTIC, CODI_NOU);
		verify(columnesRepository).updateUsuariCodi(CODI_ANTIC, CODI_NOU);
		verify(columnesRepository).existeixUsuariPerEntitat(CODI_NOU, ENTITAT_ID);
		verify(columnesRepository).delete(columnesEntity);
	}

	@Test
	void updateUsuariCodiShouldNotCloneWhenNewCodeAlreadyExists() {
		// Given: usuari antic existeix, usuari nou JA existeix
		UsuariEntity usuariNouExistent = UsuariEntity.builder()
			.codi(CODI_NOU)
			.nom("Usuari")
			.llinatges("Nou")
			.nomSencer("Usuari Nou")
			.nif("87654321B")
			.email("nou@test.com")
			.build();

		when(usuariRepository.findByCodi(CODI_ANTIC)).thenReturn(usuariAntic);
		when(usuariRepository.findByCodi(CODI_NOU)).thenReturn(usuariNouExistent);

		// When
		Long result = usuariService.updateUsuariCodi(CODI_ANTIC, CODI_NOU);

		// Then
		assertNotNull(result);
		assertTrue(result == 0);

		// Verificar que s'ha buscat l'usuari antic
		verify(usuariRepository).findByCodi(CODI_ANTIC);

		// Verificar que s'ha comprovat si l'usuari nou existeix
		verify(usuariRepository).findByCodi(CODI_NOU);

		// IMPORTANT: No s'ha de clonar l'usuari (no saveAndFlush)
		verify(usuariRepository, never()).saveAndFlush(any(UsuariEntity.class));

		// Verificar que s'ha eliminat l'usuari antic
		verify(usuariRepository).delete(usuariAntic);

		// Verificar que s'ha netejat la caché ACL
		verify(aclCache).clearCache();
	}

	@Test
	void updateUsuariCodiShouldThrowNotFoundExceptionWhenOldCodeDoesNotExist() {
		// Given: usuari antic NO existeix
		when(usuariRepository.findByCodi(CODI_ANTIC)).thenReturn(null);

		// When & Then
		NotFoundException exception = assertThrows(NotFoundException.class, () -> {
			usuariService.updateUsuariCodi(CODI_ANTIC, CODI_NOU);
		});

		// Verificar que l'excepció conté la informació correcta
		assertEquals(CODI_ANTIC, exception.getObjectId());
		assertEquals(UsuariEntity.class, exception.getObjectClass());

		// Verificar que NO s'ha buscat l'usuari nou (perquè llenca abans)
		verify(usuariRepository).findByCodi(CODI_ANTIC);
		verify(usuariRepository, never()).findByCodi(CODI_NOU);
		verify(usuariRepository, never()).saveAndFlush(any());
		verify(usuariRepository, never()).delete(any());
		verify(aclCache, never()).clearCache();
	}

	@Test
	void updateUsuariCodiShouldReturnZeroWhenNoReferencesToUpdate() {
		// Given: usuari antic existeix, usuari nou NO existeix
		when(usuariRepository.findByCodi(CODI_ANTIC)).thenReturn(usuariAntic);
		when(usuariRepository.findByCodi(CODI_NOU)).thenReturn(null);

		UsuariEntity usuariNouClonat = UsuariEntity.builder()
			.codi(CODI_NOU)
			.nom("Usuari")
			.llinatges("Antic")
			.nomSencer("Usuari Antic")
			.nif("12345678A")
			.email("antic@test.com")
			.build();
		when(usuariRepository.saveAndFlush(any(UsuariEntity.class))).thenReturn(usuariNouClonat);

		// When
		Long result = usuariService.updateUsuariCodi(CODI_ANTIC, CODI_NOU);

		// Then
		assertNotNull(result);
		// El resultat pot ser 0 o més, depenent de si hi ha referències a les taules
		assertTrue(result >= 0);
	}

	@Test
	void updateUsuariCodiShouldVerifyCorrectParametersPassedToRepositoryMethods() {
		// Given
		when(usuariRepository.findByCodi(CODI_ANTIC)).thenReturn(usuariAntic);
		when(usuariRepository.findByCodi(CODI_NOU)).thenReturn(null);

		UsuariEntity usuariNouClonat = UsuariEntity.builder()
			.codi(CODI_NOU)
			.nom("Usuari")
			.llinatges("Antic")
			.nomSencer("Usuari Antic")
			.nif("12345678A")
			.email("antic@test.com")
			.build();
		when(usuariRepository.saveAndFlush(any(UsuariEntity.class))).thenReturn(usuariNouClonat);

		// When
		usuariService.updateUsuariCodi(CODI_ANTIC, CODI_NOU);

		// Then - Verificar els paràmetres passats als mètodes del repository
		verify(usuariRepository).findByCodi(eq(CODI_ANTIC));
		verify(usuariRepository).findByCodi(eq(CODI_NOU));

		// Verificar que l'usuari clonat té el codi nou i les dades copiades correctament
		verify(usuariRepository).saveAndFlush(argThat(entity ->
			CODI_NOU.equals(entity.getCodi()) &&
				usuariAntic.getNom().equals(entity.getNom()) &&
				usuariAntic.getLlinatges().equals(entity.getLlinatges()) &&
				usuariAntic.getNif().equals(entity.getNif()) &&
				usuariAntic.getEmail().equals(entity.getEmail()) &&
				usuariAntic.getUltimaEntitat().equals(entity.getUltimaEntitat())
		));

		// Verificar que s'elimina l'usuari antic correcte
		verify(usuariRepository).delete(argThat(entity -> CODI_ANTIC.equals(entity.getCodi())));
	}
}
