package es.caib.notib.logic.intf.model;

import es.caib.notib.logic.intf.base.annotation.ResourceArtifact;
import es.caib.notib.logic.intf.base.annotation.ResourceConfig;
import es.caib.notib.logic.intf.base.model.BaseResource;
import es.caib.notib.logic.intf.base.model.ResourceArtifactType;
import es.caib.notib.logic.intf.base.model.ResourceReference;
import es.caib.notib.logic.intf.dto.AplicacioApiVersio;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.FieldNameConstants;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

/**
 * Informació d'estadístiques d'una aplicació.
 *
 * @author Límit Tecnologies
 */
@Getter
@Setter
@NoArgsConstructor
@FieldNameConstants
@ResourceConfig(
	descriptionField = AplicacioResource.Fields.usuariCodi,
	artifacts = {
		@ResourceArtifact(
			type = ResourceArtifactType.FILTER,
			code = MonitorAplicacioResource.FILTER_CODE,
			formClass = MonitorAplicacioResource.MonitorAplicacioResourceFilter.class)
	}
)
public class MonitorAplicacioResource extends BaseResource<Long> {

	public static final String FILTER_CODE = "FILTER_MONITOR_APLICACIO";

	private AplicacioApiVersio versioApi;
	private LocalDateTime createdDate;
	private LocalDateTime lastModifiedDate;
	private String url;
	private Long numCrides;
	private ResourceReference<AplicacioResource, Long> aplicacio;


	@Getter
	@Setter
	@NoArgsConstructor
	public static class MonitorAplicacioResourceFilter implements Serializable {

		private String aplicacio;
		private String url;
		private Long numCrides;
		private AplicacioApiVersio versioApi;
		private Date createdDateInici;
		private Date createdDateFinal;
		private Date lastModifiedDateInici;
		private Date lastModifiedDateFinal;

		public boolean isAplicacioNull() { return aplicacio == null || aplicacio.isEmpty(); }
		public boolean isUrlNull() { return url == null || url.isEmpty(); }
		public boolean isNumCridesNull() { return numCrides == null; }
		public boolean isVersioApiNull() { return versioApi == null; }
		public boolean isCreatedDateIniciNull() { return createdDateInici == null; }
		public boolean isCreatedDateFinalNull() { return createdDateFinal == null; }
		public boolean isLastModifiedDateIniciNull() { return lastModifiedDateInici == null; }
		public boolean isLastModifiedDateFinalNull() { return lastModifiedDateFinal == null; }


	}


}
