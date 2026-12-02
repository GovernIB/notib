package es.caib.notib.persist.resourcerepository;

import es.caib.notib.logic.intf.dto.AplicacioApiVersio;
import es.caib.notib.persist.base.repository.BaseRepository;
import es.caib.notib.persist.resourceentity.MonitorAplicacioResourceEntity;

import java.util.Optional;

/**
 * Repositori per a la gestió d'aplicacions.
 *
 * @author Límit Tecnologies
 */
public interface MonitorAplicacioResourceRepository extends BaseRepository<MonitorAplicacioResourceEntity, Long> {

	Optional<MonitorAplicacioResourceEntity> findByAplicacioUsuariCodiAndUrlAndVersioApi(String usuariCodi, String url, AplicacioApiVersio versio);

}
