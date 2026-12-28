package es.caib.notib.logic.intf.dto.usuari;

import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
public class CanviCodiUsuariResposta implements Serializable {

	private boolean ok;
	private String error;
	private boolean usuariActual;
	private boolean usuariAnticExists;
	private boolean usuariNouExists;
	private Long registresModificats;
	private Long duracio;
}
