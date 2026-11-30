package es.caib.notib.logic.resourceservice;

import es.caib.notib.logic.base.service.BaseMutableResourceService;
import es.caib.notib.logic.helper.NotibPermissionHelper;
import es.caib.notib.logic.intf.base.exception.AnswerRequiredException;
import es.caib.notib.logic.intf.model.AplicacioEstadisticaResource;
import es.caib.notib.logic.intf.model.AplicacioResource;
import es.caib.notib.logic.intf.resourceservice.AplicacioEstadisticaResourceService;
import es.caib.notib.logic.intf.resourceservice.AplicacioResourceService;
import es.caib.notib.persist.resourceentity.AplicacioEstadisticaResourceEntity;
import es.caib.notib.persist.resourceentity.AplicacioResourceEntity;
import es.caib.notib.persist.resourcerepository.AplicacioResourceRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.acls.domain.BasePermission;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * Implementació del servei de gestió d'estadístiques d'aplicacions client.
 *
 * @author Límit Tecnologies
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AplicacioEstadisticaResourceServiceImpl extends BaseMutableResourceService<AplicacioEstadisticaResource, Long, AplicacioEstadisticaResourceEntity> implements AplicacioEstadisticaResourceService {

}
