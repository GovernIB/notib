/**
 *
 */
package es.caib.notib.persist.entity;

import es.caib.notib.logic.intf.dto.AplicacioDto;
import es.caib.notib.logic.intf.dto.AplicacioApiVersio;
import es.caib.notib.persist.audit.NotibAuditable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.ForeignKey;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import javax.persistence.*;
import java.time.LocalTime;

/**
 * Classe del model de dades que representa una aplicació amb
 * accés a NOTIB.
 *
 * @author Limit Tecnologies <limit@limit.es>
 */
@Builder
@Getter

@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name="not_aplicacio")
@EntityListeners(AuditingEntityListener.class)
public class AplicacioEntity extends NotibAuditable<Long> {

	@Column(name = "usuari_codi", length = 64)
	protected String usuariCodi;
	@Column(name = "callback_url", length = 256)
	private String callbackUrl;
	@Column(name = "activa", nullable = false)
	private boolean activa;
	@Column(name = "header_csrf", nullable = false)
	private boolean headerCsrf;
	@Column(name = "aplicar_limit_env", nullable = false)
	private boolean aplicarLimitEnviaments = true;
	@Column(name = "horari_laboral_inici", nullable = false)
    private LocalTime horariLaboralInici;
	@Column(name = "horari_laboral_fi", nullable = false)
    private LocalTime horariLaboralFi;
	@Column(name = "max_env_min_laboral", nullable = false)
    private Integer maxEnviamentsMinutLaboral;
	@Column(name = "max_env_min_no_laboral", nullable = false)
    private Integer maxEnviamentsMinutNoLaboral;
	@Column(name = "max_env_dia_laboral", nullable = false)
    private Integer maxEnviamentsDiaLaboral;
	@Column(name = "max_env_dia_no_laboral", nullable = false)
    private Integer maxEnviamentsDiaNoLaboral;
	@Column(name = "darrera_versio_api")
	@Enumerated(EnumType.STRING)
	private AplicacioApiVersio darreraVersioApi;

	@ManyToOne(optional = false, fetch = FetchType.LAZY)
	@JoinColumn(name = "entitat_id", nullable = false)
	@ForeignKey(name = "not_aplicacio_entitat_fk")
	protected EntitatEntity entitat;

	public void update(AplicacioDto aplicacio) {

		usuariCodi = aplicacio.getUsuariCodi();
		callbackUrl = aplicacio.getCallbackUrl();
		headerCsrf = aplicacio.isHeaderCsrf();
        horariLaboralInici = aplicacio.getHorariLaboralInici();
        horariLaboralFi = aplicacio.getHorariLaboralFi();
        maxEnviamentsMinutLaboral = aplicacio.getMaxEnviamentsMinutLaboral();
        maxEnviamentsMinutNoLaboral = aplicacio.getMaxEnviamentsMinutNoLaboral();
        maxEnviamentsDiaLaboral = aplicacio.getMaxEnviamentsDiaLaboral();
        maxEnviamentsDiaNoLaboral = aplicacio.getMaxEnviamentsDiaNoLaboral();
	}

	public void updateActiva(boolean activa) {
		this.activa = activa;
	}

	public void updateDarreraVersio(AplicacioApiVersio versio) {
		darreraVersioApi = versio;
	}

	public static Builder getBuilder(EntitatEntity entitat, String codi, String urlCallback) {
		return new Builder(entitat, codi, urlCallback);
	}

	public static class Builder {
		AplicacioEntity built;
		Builder(EntitatEntity entitat, String usuariCodi, String callbackUrl) {
			built = new AplicacioEntity();
			built.entitat = entitat;
			built.usuariCodi = usuariCodi;
			built.callbackUrl = callbackUrl;
			built.activa = true;
		}
		public AplicacioEntity build() {
			return built;
		}
	}

	@Override
	public int hashCode() {

		final var prime = 31;
		var result = super.hashCode();
		result = (int) (prime * result + getId());
		return result;
	}

	@Override
	public boolean equals(Object obj) {

		if (this == obj) {
			return true;
		}
		if (!super.equals(obj)) {
			return false;
		}
		if (getClass() != obj.getClass()) {
			return false;
		}
		var other = (AplicacioEntity) obj;
		return getId() == other.getId();
	}

	private static final long serialVersionUID = -2299453443943600172L;

}
