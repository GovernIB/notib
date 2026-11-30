/**
 *
 */
package es.caib.notib.api.interna.controller;

import es.caib.notib.api.interna.openapi.interficies.NotificacioApiRestV3Intf;
import es.caib.notib.client.domini.DadesConsulta;
import es.caib.notib.client.domini.PermisConsulta;
import es.caib.notib.client.domini.RespostaAltaV2;
import es.caib.notib.client.domini.RespostaConsultaDadesRegistreV2;
import es.caib.notib.client.domini.RespostaConsultaEstatEnviamentV2;
import es.caib.notib.client.domini.RespostaConsultaEstatNotificacioV2;
import es.caib.notib.client.domini.RespostaConsultaJustificantEnviament;
import es.caib.notib.client.domini.ampliarPlazo.AmpliarPlazoOE;
import es.caib.notib.client.domini.ampliarPlazo.RespuestaAmpliarPlazoOE;
import es.caib.notib.logic.intf.dto.AplicacioApiVersio;
import es.caib.notib.logic.intf.dto.anular.Anulacio;
import es.caib.notib.logic.intf.dto.anular.RespostaAnular;
import es.caib.notib.logic.intf.dto.notificacio.Notificacio;
import es.caib.notib.logic.intf.dto.notificacio.NotificacioV3;
import es.caib.notib.logic.intf.service.AplicacioService;
import es.caib.notib.logic.intf.service.EnviamentSmService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.UnsupportedEncodingException;
import java.util.Date;

/**
 * Controlador del servei REST per a la gestio de notificacions.
 *
 * @author Limit Tecnologies <limit@limit.es>
 */
@Slf4j
@RestController
@RequestMapping("/notificacio/v3")
public class NotificacioApiRestV3Controller extends NotificacioApiRestBaseController implements NotificacioApiRestV3Intf {

	@Autowired
	private EnviamentSmService enviamentSmService;
	@Autowired
	private AplicacioService aplicacioService;

	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping(value = "/alta", produces = MediaType.APPLICATION_JSON_VALUE)
	public RespostaAltaV2 alta(@RequestBody NotificacioV3 notificacio) {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.v3, "/alta");
		try {
			var not = new Notificacio(notificacio);
			var resposta = notificacioServiceWs.altaV2(not);
//			resposta.getReferenciesAsV1().forEach(r -> enviamentSmService.altaEnviament(r.getReferencia()));
			return resposta;
		} catch (Exception e) {

			var usr = auth.getName();
			var rols = auth.getAuthorities();
			log.error("Error donant d'alta la notificació usuari: " + usr + " rols : " + rols, e);
			return RespostaAltaV2.builder().error(true).errorDescripcio(getErrorDescripcio(e)).errorData(new Date()).build();
		}
	}

	@PostMapping(value = "/anular", produces = MediaType.APPLICATION_JSON_VALUE)
	public RespostaAnular anular(@RequestBody Anulacio anulacio) {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.v3, "/anular");
		try {
			return notificacioServiceWs.anular(anulacio);
		} catch (Exception e) {
			var usr = auth.getName();
			var rols = auth.getAuthorities();
			log.error("Error anulant els enviaments. Usuari: " + usr + " rols : " + rols, e);
			return RespostaAnular.builder().build();
		}
	}

	@GetMapping(value = {"/consultaEstatNotificacio/{identificador}"}, produces = MediaType.APPLICATION_JSON_VALUE)
	public RespostaConsultaEstatNotificacioV2 consultaEstatNotificacio(HttpServletRequest request, @PathVariable("identificador") String identificador) {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.v3, "/consultaEstatNotificacio/{identificador}");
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

	@GetMapping(value = {"/consultaEstatEnviament/{referencia}"}, produces = MediaType.APPLICATION_JSON_VALUE)
	public RespostaConsultaEstatEnviamentV2 consultaEstatEnviament(HttpServletRequest request, @PathVariable("referencia") String referencia) throws UnsupportedEncodingException {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.v3, "/consultaEstatEnviament/{referencia}");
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
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.v3, "/consultaDadesRegistre");
		try {
			return notificacioServiceWs.consultaDadesRegistreV2(dadesConsulta);
		} catch (Exception e) {
			return RespostaConsultaDadesRegistreV2.builder().error(true).errorDescripcio(getErrorDescripcio(e)).build();
		}
	}

	@GetMapping(value = {"/consultaJustificantNotificacio/{referencia}"}, produces = MediaType.APPLICATION_JSON_VALUE)
	public RespostaConsultaJustificantEnviament consultaJustificantV2(HttpServletRequest request, @PathVariable("referencia") String referencia) {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.v3, "/consultaJustificantNotificacio/{referencia}");
		var resposta = consultaJustificant(request);
		var contingut = resposta.getJustificant().getContingut();
		resposta.getJustificant().setContingut(org.apache.commons.codec.binary.Base64.encodeBase64(contingut));
		return resposta;
	}

	@GetMapping(value = {"/consultaJustificantNotificacioRaw/{referencia}"}, produces = MediaType.APPLICATION_JSON_VALUE)
	public RespostaConsultaJustificantEnviament consultaJustificantV2Raw(HttpServletRequest request, @PathVariable("referencia") String referencia) {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.v3, "/consultaJustificantNotificacioRaw/{referencia}");
		return consultaJustificant(request);
	}


	@ResponseStatus(HttpStatus.CREATED)
	@PostMapping(value = "/permisConsulta", produces = MediaType.APPLICATION_JSON_VALUE)
	public String donarPermisConsultaV2(@RequestBody PermisConsulta permisConsulta) {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.v3, "/permisConsulta");
		return donarPermisConsulta(permisConsulta);
	}

	@PostMapping(value = {"/ampliarPlazo"}, produces="application/json")
	@ResponseBody
	public RespuestaAmpliarPlazoOE ampliarPlazo(@RequestBody AmpliarPlazoOE ampliarPlazo, HttpServletRequest request, HttpServletResponse response) {

		var auth = SecurityContextHolder.getContext().getAuthentication();
		aplicacioService.updateVersioApi(auth.getName(), AplicacioApiVersio.v3, "/ampliarPlazo");
		var resposta = notificacioServiceWs.ampliarPlazo(ampliarPlazo);
		return resposta;
	}

}
