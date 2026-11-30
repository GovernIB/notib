/**
 *
 */
package es.caib.notib.api.interna.controller;

import es.caib.notib.client.domini.DadesConsulta;
import es.caib.notib.client.domini.PermisConsulta;
import es.caib.notib.client.domini.RespostaAltaV2;
import es.caib.notib.client.domini.RespostaConsultaDadesRegistreV2;
import es.caib.notib.client.domini.RespostaConsultaEstatEnviamentV2;
import es.caib.notib.client.domini.RespostaConsultaEstatNotificacioV2;
import es.caib.notib.client.domini.RespostaConsultaJustificantEnviament;
import es.caib.notib.logic.intf.dto.AplicacioApiVersio;
import es.caib.notib.logic.intf.dto.notificacio.Notificacio;
import es.caib.notib.logic.intf.service.EnviamentSmService;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import java.io.UnsupportedEncodingException;
import java.util.Date;

/**
 * Controlador del servei REST per a la gestio de notificacions.
 *
 * @author Limit Tecnologies <limit@limit.es>
 */
@Deprecated
@Hidden
@Slf4j
@RestController
@RequestMapping("/api/services/notificacioV22")
public class NotificacioApiRestLegacyV2Controller extends NotificacioApiRestBaseController {

	@Autowired
	private EnviamentSmService enviamentSmService;

	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping(value = "/alta", produces = MediaType.APPLICATION_JSON_VALUE)
	public RespostaAltaV2 alta(@RequestBody Notificacio notificacio) {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.LegacyV22, "/alta");
		try {
			var resposta = notificacioServiceWs.altaV2(notificacio);
//			resposta.getReferenciesAsV1().forEach(r -> enviamentSmService.altaEnviament(r.getReferencia()));
			return resposta;
		} catch (Exception e) {
			var usr = auth.getName();
			var rols = auth.getAuthorities();
			log.error("Error donant d'alta la notificació usuari: " + usr + " rols : " + rols, e);
			return RespostaAltaV2.builder().error(true).errorDescripcio(getErrorDescripcio(e)).errorData(new Date()).build();
		}
	}

	@GetMapping(value = {"/consultaEstatNotificacio/**"}, produces = MediaType.APPLICATION_JSON_VALUE)
	public RespostaConsultaEstatNotificacioV2 consultaEstatNotificacio(HttpServletRequest request) {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.LegacyV22, "/consultaEstatNotificacio/**");
		var identificador = extractIdentificador(request);
		try {
			if (!identificador.isEmpty()) {
				return notificacioServiceWs.consultaEstatNotificacioV2(identificador);
			}
			var msg = "No s'ha informat cap identificador de la notificació";
			return RespostaConsultaEstatNotificacioV2.builder().error(true).errorDescripcio(msg).errorData(new Date()).build();
		} catch (Exception e) {
			return RespostaConsultaEstatNotificacioV2.builder().error(true).errorDescripcio(getErrorDescripcio(e)).errorData(new Date()).build();
		}
	}

	@GetMapping(value = {"/consultaEstatEnviament/**"}, produces = MediaType.APPLICATION_JSON_VALUE)
	public RespostaConsultaEstatEnviamentV2 consultaEstatEnviament(HttpServletRequest request) throws UnsupportedEncodingException {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.LegacyV22, "/consultaEstatEnviament/**");
		var referencia = extractIdentificador(request);
		try {
			if (!referencia.isEmpty()) {
				return notificacioServiceWs.consultaEstatEnviamentV2(referencia);
			}
			var msg = "No s'ha informat cap referència de l'enviament";
			return RespostaConsultaEstatEnviamentV2.builder().error(true).errorDescripcio(msg).errorData(new Date()).build();
		} catch (Exception e) {
			return RespostaConsultaEstatEnviamentV2.builder().error(true).errorDescripcio(getErrorDescripcio(e)).errorData(new Date()).build();
		}
	}

	@PostMapping(value = {"/consultaDadesRegistre"}, produces = MediaType.APPLICATION_JSON_VALUE)
	public RespostaConsultaDadesRegistreV2 consultaDadesRegistre(@RequestBody DadesConsulta dadesConsulta) {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.LegacyV22, "/consultaDadesRegistre");
		try {
			return notificacioServiceWs.consultaDadesRegistreV2(dadesConsulta);
		} catch (Exception e) {
			return RespostaConsultaDadesRegistreV2.builder().error(true).errorDescripcio(getErrorDescripcio(e)).build();
		}
	}

	@GetMapping(value = {"/consultaJustificantNotificacio/**"}, produces = MediaType.APPLICATION_JSON_VALUE)
	public RespostaConsultaJustificantEnviament consultaJustificantV2(HttpServletRequest request) {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.LegacyV22, "/consultaJustificantNotificacio/**");
		return consultaJustificant(request);
	}

	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping(value = "/permisConsulta", produces = MediaType.APPLICATION_JSON_VALUE)
	public String donarPermisConsultaV2(@RequestBody PermisConsulta permisConsulta) {

		return donarPermisConsulta(permisConsulta);
	}
}
