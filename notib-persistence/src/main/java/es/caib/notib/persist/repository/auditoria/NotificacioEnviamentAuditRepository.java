/**
 * 
 */
package es.caib.notib.persist.repository.auditoria;

import es.caib.notib.persist.entity.auditoria.NotificacioEnviamentAudit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

/**
 * Definició dels mètodes necessaris per a gestionar una entitat de base
 * de dades del tipus enviaments.
 * 
 * @author Limit Tecnologies <limit@limit.es>
 */
public interface NotificacioEnviamentAuditRepository extends JpaRepository<NotificacioEnviamentAudit, Long> {

	@Modifying
	@Query("update NotificacioEnviamentAudit nte set nte.notificaReferencia =" +
			" (select net.notificaReferencia from NotificacioEnviamentEntity net " +
			"	where net.id = nte.id) where nte.notificaReferencia is null")
	void updateReferenciesNules();

	@Query("select id from NotificacioEnviamentAudit where notificaReferencia is null")
	List<Long> findIdsSenseReferencia();

	@Modifying
	@Query("update NotificacioEnviamentAudit net set net.notificaReferencia = :referencia where net.id = :id")
	void updateReferencia(@Param("id") Long id, @Param("referencia") String referencia);

	@Query(	" from NotificacioEnviamentAudit e " +
			"where e.enviamentId = :enviamentId " +
			"  and e.id = (select max(id) from NotificacioEnviamentAudit where enviamentId = :enviamentId)")
	NotificacioEnviamentAudit findLastAudit(@Param("enviamentId") Long enviamentId);

	List<NotificacioEnviamentAudit> findByEnviamentIdOrderByCreatedDateAsc(Long enviamentId);

//	NotificacioEnviamentAudit findFirstByEnviamentIdOrderByIdDesc(Long notificacioId);

	@Modifying
	@Query(value = "UPDATE NOT_NOTIFICACIO_ENV_AUDIT SET CREATEDBY_CODI = CASE WHEN CREATEDBY_CODI = :codiAntic THEN :codiNou ELSE CREATEDBY_CODI END, " +
			"    LASTMODIFIEDBY_CODI = CASE WHEN LASTMODIFIEDBY_CODI = :codiAntic THEN :codiNou ELSE LASTMODIFIEDBY_CODI END " +
			"WHERE CREATEDBY_CODI = :codiAntic OR LASTMODIFIEDBY_CODI = :codiAntic", nativeQuery = true)
	int updateUsuariAuditoria(@Param("codiAntic") String codiAntic, @Param("codiNou") String codiNou);

}
