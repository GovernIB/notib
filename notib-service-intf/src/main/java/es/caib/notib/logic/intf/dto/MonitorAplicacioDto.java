package es.caib.notib.logic.intf.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class MonitorAplicacioDto extends AuditoriaDto {


	private AplicacioApiVersio versioApi;
	private String url;
	private Long numCrides;
	private AplicacioDto aplicacio;
}
