package es.caib.notib.logic.intf.base.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Referència a un arxiu.
 *
 * @author Límit Tecnologies
 */
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class FileReference {

	protected String name;
	protected byte[] content;
	protected String contentType;
	protected Long contentLength;
}
