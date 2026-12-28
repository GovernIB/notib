package es.caib.notib.logic.intf.model.validator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = ImageFileValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface ValidImageFile {
	String message() default "El fitxer ha de ser una imatge vàlida (jpg, jpeg, png, gif, bmp, webp, svg) de menys de 500 KB";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
