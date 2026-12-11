package es.caib.notib.logic.intf.dto.usuari;

import lombok.Getter;
import lombok.Setter;

import javax.validation.constraints.NotNull;
import java.io.Serializable;

@Getter
@Setter
public class CanviCodiUsuari implements Serializable {

	@NotNull
	private String codiAntic;
	@NotNull
	private String codiNou;
	private boolean confirmarSiNouExisteix;
}
