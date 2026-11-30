package es.caib.notib.persist.entity;

import es.caib.notib.logic.intf.dto.AplicacioApiVersio;
import es.caib.notib.persist.audit.NotibAuditable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ForeignKey;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "not_aplicacio_estadistica")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AplicacioEstadisticaEntity extends NotibAuditable<Long> implements Serializable {

	@Enumerated(EnumType.STRING)
	@Column(name = "versio_api", length = 10)
	private AplicacioApiVersio versioApi;

	@Column(name = "url", length = 255)
	private String url;

	@Column(name = "num_crides")
	private Long numCrides;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "aplicacio_id", nullable = false)
	@ForeignKey(name = "not_aplicacio_estadistica_aplicacio_fk")
	private AplicacioEntity aplicacio;


}
