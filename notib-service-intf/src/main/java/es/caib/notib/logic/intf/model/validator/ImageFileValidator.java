package es.caib.notib.logic.intf.model.validator;

import es.caib.notib.logic.intf.base.model.FileReference;
import es.caib.notib.logic.intf.util.SVGSanitizer;
import es.caib.notib.logic.intf.util.Utils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.List;

public class ImageFileValidator implements ConstraintValidator<ValidImageFile, FileReference> {

    /** Mida màxima permesa per a un fitxer d'imatge (500 KB). */
    private static final int MAX_FILE_SIZE_BYTES = 500 * 1024;

    private static final List<String> ALLOWED_MIME_TYPES = Arrays.asList(
            "image/jpeg",
            "image/png",
            "image/gif",
            "image/bmp",
            "image/webp",
            "image/svg+xml"
    );

    private static final List<String> ALLOWED_EXTENSIONS = Arrays.asList(
            "jpg", "jpeg", "png", "gif", "bmp", "webp", "svg"
    );

    @Override
    public void initialize(ValidImageFile constraintAnnotation) {
    }

    @Override
    public boolean isValid(FileReference fileReference, ConstraintValidatorContext context) {
        // Si es null, se considera válido (usar @NotNull si es obligatorio)
        if (fileReference == null) {
            return true;
        } else if (fileReference.getContent() != null && fileReference.getContent().length > 0 && !Utils.hasValue(fileReference.getContentType())) {
            //Caso: Se viene de un metodo PATCH o de un UPDATE, no tenemos información del tipo de fichero
            return true;
        }

        // Validar mida del fitxer
        if (fileReference.getContent() != null && fileReference.getContent().length > MAX_FILE_SIZE_BYTES) {
            return false;
        }

        String fileName = fileReference.getName();
        String mimeType = fileReference.getContentType();

        // Validar por extensión
        String extension = "";
        if (fileName != null) {
            extension = fileName.contains(".")
                    ? fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase()
                    : "";
            if (!ALLOWED_EXTENSIONS.contains(extension)) {
                return false;
            }
        }

        // Validar por MIME type
		boolean esSvg = "svg".equalsIgnoreCase(extension) || "image/svg+xml".equalsIgnoreCase(mimeType);

		boolean mimeValido = mimeType == null || ALLOWED_MIME_TYPES.contains(mimeType.toLowerCase());
		if (!mimeValido) {
			return false;
		}

		// Desinfectar SVG per evitar XSS
		if (esSvg && fileReference.getContent() != null && fileReference.getContent().length > 0) {
			try {
				String svg = new String(fileReference.getContent(), StandardCharsets.UTF_8);
				String sanitized = SVGSanitizer.sanitize(svg);
				fileReference.setContent(sanitized.getBytes(StandardCharsets.UTF_8));
			} catch (IllegalArgumentException e) {
				return false;
			}
		}

		return true;
	}
}
