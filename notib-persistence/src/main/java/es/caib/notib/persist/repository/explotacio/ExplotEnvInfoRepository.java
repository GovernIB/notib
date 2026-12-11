package es.caib.notib.persist.repository.explotacio;

import es.caib.notib.persist.entity.explotacio.ExplotEnvInfoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Date;
import java.util.Optional;

public interface ExplotEnvInfoRepository extends JpaRepository<ExplotEnvInfoEntity, Long> {

    Optional<ExplotEnvInfoEntity> findByEnviamentId(Long enviamentId);

    @Query("select e from ExplotEnvInfoEntity e where e.enviament.notificaReferencia = :uuid")
    Optional<ExplotEnvInfoEntity> findByUuid(@Param("uuid") String uuid);

    @Query("SELECT MIN(TRUNC(dataCreacio)) FROM ExplotEnvInfoEntity")
    Date getFirstDate();

	@Modifying
	@Query(value = "UPDATE not_explot_env_info SET USUARI_CODI = :codiNou WHERE USUARI_CODI = :codiAntic", nativeQuery = true)
	int updateUsuariCodi(@Param("codiAntic") String codiAntic, @Param("codiNou") String codiNou);
}
