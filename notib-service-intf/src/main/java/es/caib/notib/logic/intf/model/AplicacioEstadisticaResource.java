package es.caib.notib.logic.intf.model;

import es.caib.notib.logic.intf.base.model.BaseResource;
import es.caib.notib.logic.intf.base.model.ResourceReference;
import es.caib.notib.logic.intf.dto.AplicacioApiVersio;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
public class AplicacioEstadisticaResource extends BaseResource<Long> {

	private AplicacioApiVersio versioApi;
	private LocalDateTime createdDate;
	private LocalDateTime lastModifiedDate;
	private String url;
	private Long numCrides;
	private ResourceReference<AplicacioResource, Long> aplicacio;


}
