package es.caib.notib.persist.repository;

import es.caib.notib.logic.intf.dto.accioMassiva.AccioMassivaFiltre;
import es.caib.notib.persist.entity.AccioMassivaEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface AccioMassivaRepository extends JpaRepository<AccioMassivaEntity, Long>  {


    @Query("select distinct a from AccioMassivaEntity a " +
            "LEFT JOIN a.elements e " +
            "where a.entitatId = :#{#filtre.entitatId} " +
            "and (:#{#filtre.usuariCodiNull} = true or a.createdBy.codi = :#{#filtre.usuariCodi}) " +
            "and (:#{#filtre.dataIniciNull} = true or a.createdDate >= :#{#filtre.dataIniciDate}) " +
            "and (:#{#filtre.dataFiNull} = true or a.createdDate <= :#{#filtre.dataFiDate}) "+
            "and (:#{#filtre.tipusNull} = true or a.tipus =  :#{#filtre.tipus}) " +
            "and (:#{#filtre.estatNull} = true or " +
            "     (:#{#filtre.estatString} = 'FINALITZAT' and e.dataExecucio is not null and e.errorDescripcio is null) OR " +
            "     (:#{#filtre.estatString} = 'ERROR' and e.dataExecucio is not null and e.errorDescripcio is not null) OR " +
            "     (:#{#filtre.estatString} = 'PENDENT' and e.dataExecucio is null and e.errorDescripcio is null))")
    Page<AccioMassivaEntity> findAmbFiltre(AccioMassivaFiltre filtre, Pageable paginacio);



	@Modifying
	@Query(value = "UPDATE NOT_ACCIO_MASSIVA " +
		"SET CREATEDBY_CODI = CASE WHEN CREATEDBY_CODI = :codiAntic THEN :codiNou ELSE CREATEDBY_CODI END, " +
		"    LASTMODIFIEDBY_CODI = CASE WHEN LASTMODIFIEDBY_CODI = :codiAntic THEN :codiNou ELSE LASTMODIFIEDBY_CODI END " +
		"WHERE CREATEDBY_CODI = :codiAntic OR LASTMODIFIEDBY_CODI = :codiAntic",
		nativeQuery = true)
	int updateUsuariAuditoria(@Param("codiAntic") String codiAntic, @Param("codiNou") String codiNou);
}
