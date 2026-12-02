package es.caib.notib.persist.repository;

import es.caib.notib.logic.intf.model.MonitorAplicacioResource;
import es.caib.notib.persist.entity.MonitorAplicacioEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface MonitorAplicacioRepository extends JpaRepository<MonitorAplicacioEntity, Long> {

	@Query("FROM MonitorAplicacioEntity a "
		+ "WHERE (:#{#filtre.isAplicacioNull()} = true or lower(a.aplicacio.usuariCodi) like concat('%', lower(:#{#filtre.aplicacio}), '%')) "
		+ "AND (:#{#filtre.isUrlNull()} = true or lower(a.url) like concat('%', lower(:#{#filtre.url}), '%')) "
		+ "AND (:#{#filtre.isNumCridesNull()} = true or a.numCrides >= :#{#filtre.numCrides}) "
		+ "AND (:#{#filtre.isVersioApiNull()} = true or a.versioApi = :#{#filtre.versioApi}) "
		+ "AND (:#{#filtre.isCreatedDateIniciNull()} = true or a.createdDate >= :#{#filtre.createdDateInici}) "
		+ "AND (:#{#filtre.isCreatedDateFinalNull()} = true or a.createdDate <= :#{#filtre.createdDateFinal}) "
		+ "AND (:#{#filtre.isLastModifiedDateIniciNull()} = true or a.lastModifiedDate >= :#{#filtre.lastModifiedDateInici}) "
		+ "AND (:#{#filtre.isLastModifiedDateFinalNull()} = true or a.lastModifiedDate <= :#{#filtre.lastModifiedDateFinal}) "
	)
	Page<MonitorAplicacioEntity> findByFiltres(MonitorAplicacioResource.MonitorAplicacioResourceFilter filtre, Pageable paginacio);

}
