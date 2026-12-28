package es.caib.notib.logic.resourceservice;

import es.caib.notib.client.domini.EnviamentTipus;
import es.caib.notib.logic.base.helper.AuthenticationHelper;
import es.caib.notib.logic.base.service.BaseMutableResourceService;
import es.caib.notib.logic.entitat.EntitatActivarDesactivarActionExecutor;
import es.caib.notib.logic.entitat.EntitatImagesOnchangeLogicProcessor;
import es.caib.notib.logic.entitat.EntitatResectActOrgansActionExecutor;
import es.caib.notib.logic.entitat.LlibreEntitatActionExecutor;
import es.caib.notib.logic.entitat.OficinaEntitatActionExecutor;
import es.caib.notib.logic.helper.AclHelper;
import es.caib.notib.logic.helper.CacheHelper;
import es.caib.notib.logic.helper.NotibPermissionHelper;
import es.caib.notib.logic.helper.UserSessionHelper;
import es.caib.notib.logic.intf.base.config.BaseConfig;
import es.caib.notib.logic.intf.base.exception.AnswerRequiredException;
import es.caib.notib.logic.intf.base.exception.PerspectiveApplicationException;
import es.caib.notib.logic.intf.base.model.FileReference;
import es.caib.notib.logic.intf.base.model.ResourceReference;
import es.caib.notib.logic.intf.base.permission.ExtendedPermission;
import es.caib.notib.logic.intf.model.EntitatResource;
import es.caib.notib.logic.intf.model.OrganGestorResource;
import es.caib.notib.logic.intf.resourceservice.EntitatResourceService;
import es.caib.notib.logic.intf.service.EntitatService;
import es.caib.notib.logic.service.NotificacioMassivaServiceImpl;
import es.caib.notib.persist.resourceentity.EntitatResourceEntity;
import es.caib.notib.persist.resourceentity.EntregaCieResourceEntity;
import es.caib.notib.persist.resourceentity.OrganGestorResourceEntity;
import es.caib.notib.persist.resourcerepository.EntitatResourceRepository;
import es.caib.notib.persist.resourcerepository.EntregaCieResourceRepository;
import es.caib.notib.persist.resourcerepository.PagadorCieResourceRepository;
import es.caib.notib.persist.resourcerepository.PagadorPostalResourceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.acls.domain.BasePermission;
import org.springframework.security.acls.model.Permission;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.util.Map;

/**
 * Implementació del servei de gestió d'entitats.
 *
 * @author Límit Tecnologies
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class EntitatResourceServiceImpl extends BaseMutableResourceService<EntitatResource, Long, EntitatResourceEntity> implements EntitatResourceService {

	private final AclHelper aclHelper;
	private final UserSessionHelper userSessionHelper;
	private final AuthenticationHelper authenticationHelper;
	private final NotibPermissionHelper notibPermissionHelper;
	private final EntitatResourceRepository entitatResourceRepository;
	private final EntregaCieResourceRepository entregaCieResourceRepository;
	private final PagadorCieResourceRepository pagadorCieResourceRepository;
	private final PagadorPostalResourceRepository pagadorPostalResourceRepository;
	private final EntitatService entitatService;
	private final CacheHelper cacheHelper;

	@PostConstruct
	public void init() {

//		register(EntitatResource.Fields.logoCapsalera, new EntitatResourceLogoCapsaleraFieldFileManager());
		register(EntitatResource.PERSPECTIVE_PERMISSIONS, new EntitatResourcePermisosPerspectiveApplicator(authenticationHelper, userSessionHelper, notibPermissionHelper));
		register(EntitatResource.ACTION_LLIBRE_ENTITAT, new LlibreEntitatActionExecutor(entitatService));
		register(EntitatResource.ACTION_OFICINA_ENTITAT, new OficinaEntitatActionExecutor(entitatService));
		var activarAction = new EntitatActivarDesactivarActionExecutor(entitatService, cacheHelper);
		register(EntitatResource.ACTION_ACTIVAR, activarAction);
		register(EntitatResource.ACTION_DESACTIVAR, activarAction);
		register(EntitatResource.ACTION_RESET_ACT_ORGANS, new EntitatResectActOrgansActionExecutor(entitatService));
		register(EntitatResource.Fields.logoImgFile, new EntitatImagesOnchangeLogicProcessor());
		register(EntitatResource.Fields.faviconImgFile, new EntitatImagesOnchangeLogicProcessor());
		register(EntitatResource.Fields.menuImgFile, new EntitatImagesOnchangeLogicProcessor());
		register(EntitatResource.Fields.blackLogoImgFile, new EntitatImagesOnchangeLogicProcessor());
		register(EntitatResource.Fields.blackFaviconImgFile, new EntitatImagesOnchangeLogicProcessor());
		register(EntitatResource.Fields.blackMenuImgFile, new EntitatImagesOnchangeLogicProcessor());
	}

	@Override
	protected void afterConversion(EntitatResourceEntity entity, EntitatResource resource) {

		resource.setAclEntryCount(aclHelper.count(AclHelper.ENTITAT_CLASS, entity.getId(), null));
		resource.setLogoImgFile(getFileReferenceByBytes("logo",  resource.getLogoImgBytes()));
		resource.setFaviconImgFile(getFileReferenceByBytes("faviconLogo",  resource.getFaviconImgBytes()));
		resource.setMenuImgFile(getFileReferenceByBytes("menuLogo",  resource.getMenuImgBytes()));
		resource.setBlackLogoImgFile(getFileReferenceByBytes("logo",  resource.getBlackLogoImgBytes()));
		resource.setBlackFaviconImgFile(getFileReferenceByBytes("faviconLogo",  resource.getBlackFaviconImgBytes()));
		resource.setBlackMenuImgFile(getFileReferenceByBytes("menuLogo",  resource.getBlackMenuImgBytes()));

		if (entity.getEntregaCie() == null) {
			return;
		}
		var pagadorCie = entity.getEntregaCie().getPagadorCie();
		resource.setEntregaCiePagadorCie(ResourceReference.toResourceReference(pagadorCie.getId(), pagadorCie.getNom()));
		var pagadorPostal = entity.getEntregaCie().getPagadorPostal();
		resource.setEntregaCiePagadorPostal(ResourceReference.toResourceReference(pagadorPostal.getId(), pagadorPostal.getNomContracteNum()));

	}

	private FileReference getFileReferenceByBytes(String name, byte[] bytes) {
		if (bytes == null) return null;
		return new FileReference(name, bytes, null, null);
	}

	@Override
	protected String additionalSpringFilter(String currentSpringFilter, String[] namedQueries, boolean isSingleResult) {
		return notibPermissionHelper.entitatAdditionalSpringFilter("id");
	}

	@Override
	protected void beforeCreateEntity(EntitatResourceEntity entity, EntitatResource resource, Map<String, AnswerRequiredException.AnswerValue> answers) {
		notibPermissionHelper.entitatCheckAdminPermissionThrows(getResourceClass(), null, null, BasePermission.CREATE);
	}

	@Override
	protected void beforeCreateSave(EntitatResourceEntity entity, EntitatResource resource, Map<String, AnswerRequiredException.AnswerValue> answers) {
		beforeCreateUpdate(entity, resource);
	}

	@Override
	protected void beforeUpdateSave(EntitatResourceEntity entity, EntitatResource resource, Map<String, AnswerRequiredException.AnswerValue> answers) {
		beforeCreateUpdate(entity, resource);
	}

	private void beforeCreateUpdate(EntitatResourceEntity entity, EntitatResource resource) {

		// Gestiona la entrega CIE
		if (!resource.isEntregaCieActiva()) {
			if (entity.getEntregaCie() != null) {
				entregaCieResourceRepository.delete(entity.getEntregaCie());
				entity.setEntregaCie(null);
			}
			return;
		}
		if (resource.getEntregaCiePagadorPostal() == null || resource.getEntregaCiePagadorCie() == null) {
			return;
		}
		var pagadorPostal = pagadorPostalResourceRepository.findById(resource.getEntregaCiePagadorPostal().getId());
		var pagadorCie = pagadorCieResourceRepository.findById(resource.getEntregaCiePagadorCie().getId());
		if (pagadorPostal.isEmpty() || pagadorCie.isEmpty()) {
			return;
		}
		if (entity.getEntregaCie() == null) {
			var entregaCie = EntregaCieResourceEntity.builder().pagadorPostal(pagadorPostal.get()).pagadorCie(pagadorCie.get()).build();
			entity.setEntregaCie(entregaCieResourceRepository.save(entregaCie));
			return;
		}
		entity.getEntregaCie().setPagadorPostal(pagadorPostal.get());
		entity.getEntregaCie().setPagadorCie(pagadorCie.get());
	}

	@Override
	protected void beforeUpdateEntity(EntitatResourceEntity entity, EntitatResource resource, Map<String, AnswerRequiredException.AnswerValue> answers) {
		notibPermissionHelper.entitatCheckAdminPermissionThrows(getResourceClass(), resource.getId(), resource.getId(), BasePermission.WRITE);
	}

	@Override
	protected void beforeDelete(EntitatResourceEntity entity, Map<String, AnswerRequiredException.AnswerValue> answers) {
		notibPermissionHelper.entitatCheckAdminPermissionThrows(getResourceClass(), entity.getId(), entity.getId(), BasePermission.DELETE);
	}

	public boolean validarCodiNoRepetit(Long id, String codi) {

		var entitats =  id != null ? entitatResourceRepository.findByIdNotLikeAndCodi(id, codi) : entitatResourceRepository.findByCodi(codi);
		return entitats.isEmpty();
	}

	public boolean validarCodiDir3NoRepetit(Long id, String codi) {

		var entitats = id != null ? entitatResourceRepository.findByIdNotLikeAndDir3Codi(id, codi) : entitatResourceRepository.findByDir3Codi(codi);
		return entitats.isEmpty();
	}

	/**
	 * Perspectiva per a emplenar els camps que indiquen els tipus de remeses que es poden crear.
	 *   - crearNotificacions
	 *   - crearComunicacions
	 *   - crearSir
	 */
	@RequiredArgsConstructor
	public static class EntitatResourcePermisosPerspectiveApplicator implements PerspectiveApplicator<EntitatResourceEntity, EntitatResource> {

		private final AuthenticationHelper authenticationHelper;
		private final UserSessionHelper userSessionHelper;
		private final NotibPermissionHelper notibPermissionHelper;

		@Override
		public void applySingle(String code, EntitatResourceEntity entity, EntitatResource resource) throws PerspectiveApplicationException {

			// Es determina pel rol seleccionat a la capçalera (no per isCurrentUserInRole): un usuari pot
			// tenir concedits més d'un rol alhora (p.ex. usuari i administrador d'òrgan), i
			// isCurrentUserInRole(ROLE_USER) seguia essent true encara que estigués treballant amb el rol
			// d'administrador d'òrgan seleccionat, mostrant el botó de "nova remesa" fora del rol usuari.
			var rolActual = userSessionHelper.getCurrentRol();
			boolean isRoleUser = rolActual != null
					? BaseConfig.ROLE_USER.equals(rolActual)
					: authenticationHelper.isCurrentUserInRole(BaseConfig.ROLE_USER);
			Long currentEntitatId = userSessionHelper.getCurrentEntitatId();
			// Només els usuaris normals poden crear remeses
			if (!isRoleUser || currentEntitatId == null) {
				resource.setCrearNotificacions(false);
				resource.setCrearComunicacions(false);
				resource.setCrearSir(false);
				return;
			}
			resource.setCrearNotificacions(
				checkPermisRemesa(
					notibPermissionHelper.getOrganGestorNotificacioCreatePermission(EnviamentTipus.NOTIFICACIO),
					notibPermissionHelper.getProcedimentNotificacioCreatePermission(EnviamentTipus.NOTIFICACIO),
					false,
					false));
			resource.setCrearComunicacions(
				checkPermisRemesa(
					notibPermissionHelper.getOrganGestorNotificacioCreatePermission(EnviamentTipus.COMUNICACIO),
					notibPermissionHelper.getProcedimentNotificacioCreatePermission(EnviamentTipus.COMUNICACIO),
					null,
					true));
			resource.setCrearSir(
				checkPermisRemesa(
					notibPermissionHelper.getOrganGestorNotificacioCreatePermission(EnviamentTipus.SIR),
					notibPermissionHelper.getProcedimentNotificacioCreatePermission(EnviamentTipus.SIR),
					null,
					true));
		}
		/**
		 * Es mira si es tenen permisos per a crear un tipus de remesa.Es verifica si es te el permís corresponent
		 * sobre algun òrgan gestor, sobre algun procediment/servei o sobre alguna combinació procediment/servei - òrgan gestor.
		 *
		 * @param permisOrgansGestors el permís sobre els òrgans gestors que es vol comprovar.
		 * @param permisProcediments el permís sobre els procediments/serveis que es vol comprovar.
		 * @param isServei false si es volen consultar els procediments, true si es volen consultar els serveis o null si és volen consultar tant procediments com serveis.
		 * @param isComunicacio indica si s'està comprovant una comunicació.
		 * @return true si es tenen permisos per a crear el tipus de remesa o false en cas contrari.
		 */
		private boolean checkPermisRemesa(Permission permisOrgansGestors, Permission permisProcediments, Boolean isServei, boolean isComunicacio) {

			// 1. Evaluar permisos sobre órganos gestores
			boolean tePermisOrgan = !notibPermissionHelper.organGestorIdsWithPermissionRecursive(permisOrgansGestors).isEmpty();
			boolean tePermisComunicacioSenseProc = !notibPermissionHelper.organGestorIdsWithPermissionRecursive(ExtendedPermission.PERM9).isEmpty();

			// 2. Evaluar permisos sobre procedimientos/servicios (comunes o no comunes)
			boolean tePermisProcedimentNoComu = !notibPermissionHelper.procedimentServeiNoComuIdsWithPermission(permisProcediments, isServei).isEmpty();
			boolean tePermisProcedimentComu = !notibPermissionHelper.procedimentServeiComuOrganGestorIdsWithPermission(permisProcediments, isServei).isEmpty();

			// Tiene permiso en algún procedimiento (sea común o no común)
			boolean tePermisProcediment = tePermisProcedimentNoComu || tePermisProcedimentComu;

			// 3. NUEVA REGLA: Si NO es comunicación, necesita permiso en Órgano Y en Procedimiento
			if (!isComunicacio) {
				return tePermisOrgan && tePermisProcediment;
			}

			// 4. REGLA ORIGINAL: Si SÍ es comunicación, basta con cumplir cualquiera de las condiciones anteriores
			// (Se mantiene la lógica original de tu código como fallback)
			return tePermisOrgan
				|| tePermisComunicacioSenseProc
				|| tePermisProcedimentNoComu
				|| tePermisProcedimentComu;
		}
	}

	/**
	 * FieldFileManager pel camp de logo de la capçalera.
	 */
//	public static class EntitatResourceLogoCapsaleraFieldFileManager implements FieldFileManager<EntitatResourceEntity> {
//
//		@Override
//		public FileReference read(EntitatResourceEntity entity, String fieldName) {
//
//			var content = entity.getLogoCapsalera();
//			return content != null ? new FileReference("logo.jpg", content, "image/jpeg", content.length) : null;
//		}
//
//		@Override
//		public void save(EntitatResourceEntity entity, String fieldName, FileReference fileReference) {
//			entity.setLogoCapsalera(fileReference != null ? fileReference.getContent() : null);
//		}
//
//		@Override
//		public void delete(EntitatResourceEntity entity, String fieldName) {
//			entity.setLogoCapsalera(null);
//		}
//	}

}
