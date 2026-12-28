/**
 *
 */
package es.caib.notib.persist.repository;

import es.caib.comanda.model.management.Usuari;
import es.caib.notib.logic.intf.dto.permis.PermisosUsuarisFiltre;
import es.caib.notib.persist.entity.UsuariEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;


/**
 * Definició dels mètodes necessaris per a gestionar una entitat de base
 * de dades del tipus usuari.
 *
 * @author Limit Tecnologies <limit@limit.es>
 */
public interface UsuariRepository extends JpaRepository<UsuariEntity, String> {

	UsuariEntity findByCodi(String codi);

	@Transactional(readOnly = true, propagation = Propagation.REQUIRES_NEW)
	@Query("from UsuariEntity u where u.codi = :codi")
	Optional<UsuariEntity> getByCodiReadOnlyNewTransaction(@Param("codi") String codi);


	@Query("select u from UsuariEntity u "
			+ "where lower(u.nomSencer) like concat('%', lower(:text), '%') "
			+ "or lower(u.nom) like concat('%', lower(:text), '%')"
			+ "or lower(u.llinatges) like concat('%', lower(:text), '%')"
			+ "or (u.codi) like concat('%', lower(:text), '%')"
			+ "order by u.nom desc")
	List<UsuariEntity> findByText(@Param("text") String text);

	@Query("select u.idioma from UsuariEntity u where u.codi = :codi")
	String getIdiomaUsuari(@Param("codi") String codi);

	@Query("select u.numElementsPaginaDefecte from UsuariEntity u where u.codi = :codi")
	String getNumElementsPaginaDefecte(@Param("codi") String codi);

	@Query(value = "SELECT DISTINCT rol FROM  (SELECT nas.SID AS rol  FROM NOT_ACL_SID nas WHERE nas.PRINCIPAL = 0 " +
			"UNION SELECT ng.CODI AS rol FROM NOT_GRUP ng)", nativeQuery = true)
	Set<String> getNotibRolsDisponibles(@Param("codi") String codi);

	Optional<UsuariEntity> getByCodi(String name);

	@Query(	"select distinct u.codi " +
			"  from UsuariEntity u " +
			" order by u.codi")
	List<String> findCodiAll();

	@Modifying
	@Query(value = "UPDATE NOT_ACL_SID SET SID = :codiNou WHERE SID = :codiAntic AND PRINCIPAL = 1 AND NOT EXISTS (SELECT 1 FROM NOT_ACL_SID WHERE SID = :codiNou AND PRINCIPAL = 1)", nativeQuery = true)
	int updateUsuariPermis(@Param("codiAntic") String codiAntic, @Param("codiNou") String codiNou);

	@Query(value = "from UsuariEntity u where (:#{#filtre.usuariCodiNull} = true or u.codi =  :#{#filtre.usuariCodi})")
	Page<UsuariEntity> findAmbFiltre(PermisosUsuarisFiltre filtre, Pageable paginacioParams);


	// Fusió de permisos ACL quan l'usuari nou ja té SID propi
// ========================================================

	/** Elimina les entrades ACL de l'usuari antic que l'usuari nou ja té (mateix objecte, permís i tipus). */
	@Modifying
	@Query(value = "DELETE FROM NOT_ACL_ENTRY o " +
		"WHERE o.SID = (SELECT ID FROM NOT_ACL_SID WHERE SID = :codiAntic AND PRINCIPAL = 1) " +
		"AND EXISTS (SELECT 1 FROM NOT_ACL_ENTRY n " +
		"            WHERE n.SID = (SELECT ID FROM NOT_ACL_SID WHERE SID = :codiNou AND PRINCIPAL = 1) " +
		"            AND n.ACL_OBJECT_IDENTITY = o.ACL_OBJECT_IDENTITY " +
		"            AND n.MASK = o.MASK " +
		"            AND n.GRANTING = o.GRANTING)",
		nativeQuery = true)
	int deleteUsuariPermisDuplicats(@Param("codiAntic") String codiAntic, @Param("codiNou") String codiNou);

	/** Traspassa la resta d'entrades ACL de l'usuari antic al SID de l'usuari nou. */
	@Modifying
	@Query(value = "UPDATE NOT_ACL_ENTRY " +
		"SET SID = (SELECT ID FROM NOT_ACL_SID WHERE SID = :codiNou AND PRINCIPAL = 1) " +
		"WHERE SID = (SELECT ID FROM NOT_ACL_SID WHERE SID = :codiAntic AND PRINCIPAL = 1) " +
		"AND EXISTS (SELECT 1 FROM NOT_ACL_SID WHERE SID = :codiNou AND PRINCIPAL = 1)",
		nativeQuery = true)
	int mergeUsuariPermisEntries(@Param("codiAntic") String codiAntic, @Param("codiNou") String codiNou);

	/** Traspassa la propietat dels objectes ACL de l'usuari antic al SID de l'usuari nou. */
	@Modifying
	@Query(value = "UPDATE NOT_ACL_OBJECT_IDENTITY " +
		"SET OWNER_SID = (SELECT ID FROM NOT_ACL_SID WHERE SID = :codiNou AND PRINCIPAL = 1) " +
		"WHERE OWNER_SID = (SELECT ID FROM NOT_ACL_SID WHERE SID = :codiAntic AND PRINCIPAL = 1) " +
		"AND EXISTS (SELECT 1 FROM NOT_ACL_SID WHERE SID = :codiNou AND PRINCIPAL = 1)",
		nativeQuery = true)
	int mergeUsuariPermisOwner(@Param("codiAntic") String codiAntic, @Param("codiNou") String codiNou);

	/** Elimina el SID de l'usuari antic, un cop traspassades totes les seves referències. */
	@Modifying
	@Query(value = "DELETE FROM NOT_ACL_SID " +
		"WHERE SID = :codiAntic AND PRINCIPAL = 1 " +
		"AND EXISTS (SELECT 1 FROM NOT_ACL_SID WHERE SID = :codiNou AND PRINCIPAL = 1)",
		nativeQuery = true)
	int deleteUsuariPermisSid(@Param("codiAntic") String codiAntic, @Param("codiNou") String codiNou);



}
