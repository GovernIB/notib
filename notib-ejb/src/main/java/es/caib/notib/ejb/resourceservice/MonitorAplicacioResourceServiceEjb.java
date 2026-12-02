package es.caib.notib.ejb.resourceservice;

import es.caib.notib.ejb.config.AbstractServiceEjb;
import es.caib.notib.logic.intf.resourceservice.MonitorAplicacioResourceService;
import lombok.experimental.Delegate;

import javax.ejb.Stateless;

/**
 * EJB que implementa MonitorAplicacioResourceService. Accedeix a la funcionalitat del service Spring amb una clase delegada.
 *
 * @author Limit Tecnologies
 */
@Stateless
public class MonitorAplicacioResourceServiceEjb extends AbstractServiceEjb<MonitorAplicacioResourceService> implements MonitorAplicacioResourceService {

	@Delegate
	private MonitorAplicacioResourceService delegateService = null;

	@Override
	protected void setDelegateService(MonitorAplicacioResourceService delegateService) {
		this.delegateService = delegateService;
	}

}
