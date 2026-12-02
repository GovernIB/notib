package es.caib.notib.persist.resourceentity;

import es.caib.notib.logic.intf.base.config.BaseConfig;
import es.caib.notib.logic.intf.dto.AplicacioApiVersio;
import es.caib.notib.logic.intf.model.MonitorAplicacioResource;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ForeignKey;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = BaseConfig.DB_PREFIX + "mon_aplicacio")
@Getter
@Setter
@NoArgsConstructor
public class MonitorAplicacioResourceEntity extends BaseAuditableResourceEntity<MonitorAplicacioResource> implements Serializable {

	@Enumerated(EnumType.STRING)
	@Column(name = "versio_api", length = 10)
	private AplicacioApiVersio versioApi;
	@Column(name = "url", length = 255)
	private String url;
	@Column(name = "num_crides")
	private Long numCrides;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "aplicacio_id", nullable = false)
	@ForeignKey(name = BaseConfig.DB_PREFIX + "mon_aplicacio_aplicacio_fk")
	private AplicacioResourceEntity aplicacio;

	@Builder
	public MonitorAplicacioResourceEntity(MonitorAplicacioResource resource, AplicacioResourceEntity aplicacio) {

		this.versioApi = resource.getVersioApi();
		this.url = resource.getUrl();
		this.numCrides = resource.getNumCrides();
		this.aplicacio = aplicacio;
	}

	private static final long serialVersionUID = 1L;

}
