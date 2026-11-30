package es.caib.notib.persist.resourcerepository;

import es.caib.notib.logic.intf.dto.AplicacioApiVersio;
import es.caib.notib.persist.base.repository.BaseRepository;
import es.caib.notib.persist.resourceentity.AplicacioEstadisticaResourceEntity;

import java.util.Optional;

/**
 * Repositori per a la gestió d'aplicacions.
 *
 * @author Límit Tecnologies
 */
public interface AplicacioEstadisticaResourceRepository extends BaseRepository<AplicacioEstadisticaResourceEntity, Long> {

	Optional<AplicacioEstadisticaResourceEntity> findByAplicacioUsuariCodiAndUrlAndVersioApi(String usuariCodi, String url, AplicacioApiVersio versio);

}
