package es.caib.notib.logic.usuaris;

import es.caib.notib.logic.base.helper.AuthenticationHelper;
import es.caib.notib.logic.base.service.BaseMutableResourceService;
import es.caib.notib.logic.intf.dto.usuari.CanviCodiUsuari;
import es.caib.notib.logic.intf.base.exception.ActionExecutionException;
import es.caib.notib.logic.intf.dto.usuari.CanviCodiUsuariResposta;
import es.caib.notib.logic.intf.model.UsuariResource;
import es.caib.notib.logic.intf.service.UsuariService;
import es.caib.notib.persist.resourceentity.UsuariResourceEntity;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;
import java.util.Map;
import java.util.Objects;

@Slf4j
@AllArgsConstructor
public class CanviCodiUsuariActionExecutor implements BaseMutableResourceService.ActionExecutor<UsuariResourceEntity, CanviCodiUsuari, CanviCodiUsuariResposta> {

	private final AuthenticationHelper authenticationHelper;
	private final UsuariService usuariService;

	@Override
	public CanviCodiUsuariResposta exec(String code, UsuariResourceEntity entity, CanviCodiUsuari params) throws ActionExecutionException {

		long t0 = System.currentTimeMillis();
		if (params == null || Objects.equals(params.getCodiAntic(), params.getCodiNou())) {
			throw new ActionExecutionException(UsuariResource.class, null, code, "Els codis antic i nou no poden ser iguals");
		}
		// Validacions equivalents a UsuariController.validaCanviCodis()
		boolean usuariActual = Objects.equals(authenticationHelper.getCurrentUserName(), params.getCodiAntic());
		boolean anticExists = usuariService.findByCodi(params.getCodiAntic()) != null;
		boolean nouExists = usuariService.findByCodi(params.getCodiNou()) != null;
		if (usuariActual) {
			return CanviCodiUsuariResposta.builder()
				.ok(false)
				.usuariActual(true)
				.usuariAnticExists(anticExists)
				.usuariNouExists(nouExists)
				.duracio(System.currentTimeMillis() - t0)
				.build();
		}
		if (!anticExists) {
			return CanviCodiUsuariResposta.builder()
				.ok(false)
				.usuariAnticExists(false)
				.usuariNouExists(nouExists)
				.duracio(System.currentTimeMillis() - t0)
				.build();
		}
		if (nouExists && !params.isConfirmarSiNouExisteix()) {
			return CanviCodiUsuariResposta.builder()
				.ok(false)
				.usuariAnticExists(true)
				.usuariNouExists(true)
				.duracio(System.currentTimeMillis() - t0)
				.build();
		}
		try {
			Long registres = usuariService.updateUsuariCodi(params.getCodiAntic(), params.getCodiNou());
			return CanviCodiUsuariResposta.builder()
				.ok(true)
				.usuariAnticExists(true)
				.usuariNouExists(nouExists)
				.registresModificats(registres)
				.duracio(System.currentTimeMillis() - t0)
				.build();
		} catch (Exception ex) {
			log.error("[CanviCodiActionExecutor] Error canviant codi {} -> {}", params.getCodiAntic(), params.getCodiNou(), ex);
			throw new ActionExecutionException(UsuariResource.class, null, code, "Error modificant el codi de l'usuari: " + ex.getMessage());
		}
	}

	@Override
	public void onChange(Serializable id, CanviCodiUsuari previous, String fieldName, Object fieldValue, Map answers, String[] previousFieldNames, CanviCodiUsuari target) {
		// No cal lògica onChange: la pàgina React és custom, no el formulari genèric.
	}
}

