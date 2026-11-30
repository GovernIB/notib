package es.caib.notib.ejb.resourceservice;

import es.caib.notib.ejb.config.AbstractServiceEjb;
import es.caib.notib.logic.intf.resourceservice.AplicacioEstadisticaResourceService;
import es.caib.notib.logic.intf.resourceservice.AplicacioResourceService;
import lombok.experimental.Delegate;

import javax.ejb.Stateless;

/**
 * EJB que implementa AplicacioEstadisticaResourceService. Accedeix a la funcionalitat del service Spring amb una clase delegada.
 *
 * @author Limit Tecnologies
 */
@Stateless
public class AplicacioEstadisticaResourceServiceEjb extends AbstractServiceEjb<AplicacioEstadisticaResourceService> implements AplicacioEstadisticaResourceService {

	@Delegate
	private AplicacioEstadisticaResourceService delegateService = null;

	@Override
	protected void setDelegateService(AplicacioEstadisticaResourceService delegateService) {
		this.delegateService = delegateService;
	}

}
