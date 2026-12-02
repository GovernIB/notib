package es.caib.notib.back.controller;

import es.caib.notib.back.helper.DatatablesHelper;
import es.caib.notib.back.helper.EnumHelper;
import es.caib.notib.back.helper.RequestSessionHelper;
import es.caib.notib.logic.intf.dto.AplicacioApiVersio;
import es.caib.notib.logic.intf.model.MonitorAplicacioResource;
import es.caib.notib.logic.intf.service.AplicacioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.propertyeditors.CustomDateEditor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import javax.servlet.http.HttpServletRequest;
import java.text.SimpleDateFormat;
import java.util.Date;

@Controller
@RequestMapping("/monitorAplicacions")
public class MonitorAplicacioController extends BaseController {

	@Autowired
	private AplicacioService aplicacioService;

	private static final String MONITOR_APLICACIO_FILTRE = "monitor_aplicacio_filtre";

	@GetMapping
	public String get(HttpServletRequest request, Model model) {

		var command = getFiltreCommand(request);
		model.addAttribute("versionsApi", EnumHelper.getOptionsForEnum(AplicacioApiVersio.class, "es.caib.notib.logic.intf.dto.AplicacioApiVersio."));
		model.addAttribute("monitorAplicacioFiltreCommand", command);
		return "monitorAplicacioList";
	}

	@PostMapping
	public String post(HttpServletRequest request, MonitorAplicacioResource.MonitorAplicacioResourceFilter command, Model model ) {

		RequestSessionHelper.actualitzarObjecteSessio(request, MONITOR_APLICACIO_FILTRE, command);
		model.addAttribute("versionsApi", EnumHelper.getOptionsForEnum(AplicacioApiVersio.class, "es.caib.notib.logic.intf.dto.AplicacioApiVersio."));
		model.addAttribute("monitorAplicacioFiltreCommand", command);
		return "monitorAplicacioList";
	}

	@GetMapping(value = "/datatable")
	@ResponseBody
	public DatatablesHelper.DatatablesResponse datatable(HttpServletRequest request) {

		var params = DatatablesHelper.getPaginacioDtoFromRequest(request);
		var filtre = getFiltreCommand(request);
		var apps = aplicacioService.findMonitorAplicacions(filtre, params);
		return DatatablesHelper.getDatatableResponse(request, apps);
	}

	@InitBinder
	protected void initBinder(WebDataBinder binder) {
		binder.registerCustomEditor(Date.class, new CustomDateEditor(new SimpleDateFormat("dd/MM/yyyy"), true));
	}

	private MonitorAplicacioResource.MonitorAplicacioResourceFilter getFiltreCommand(HttpServletRequest request) {

		var command = (MonitorAplicacioResource.MonitorAplicacioResourceFilter) RequestSessionHelper.obtenirObjecteSessio(request, MONITOR_APLICACIO_FILTRE);
		if (command != null) {
			return command;
		}
		command = new MonitorAplicacioResource.MonitorAplicacioResourceFilter();
		RequestSessionHelper.actualitzarObjecteSessio(request, MONITOR_APLICACIO_FILTRE, command);
		return command;
	}
}
