package es.caib.notib.logic.resourceservice;

import es.caib.notib.logic.base.service.BaseMutableResourceService;
import es.caib.notib.logic.intf.model.MonitorAplicacioResource;
import es.caib.notib.logic.intf.resourceservice.MonitorAplicacioResourceService;
import es.caib.notib.persist.resourceentity.MonitorAplicacioResourceEntity;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

/**
 * Implementació del servei de gestió d'estadístiques d'aplicacions client.
 *
 * @author Límit Tecnologies
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class MonitorAplicacioResourceServiceImpl extends BaseMutableResourceService<MonitorAplicacioResource, Long, MonitorAplicacioResourceEntity> implements MonitorAplicacioResourceService {

}
