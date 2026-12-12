package cl.duoc.promaco.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

// Anotación propia: valida que el RUN venga sin puntos ni guion (7 a 9 caracteres)
// y que su dígito verificador sea correcto (módulo 11). Ej: 190110222
@Target({ElementType.FIELD, ElementType.PARAMETER, ElementType.RECORD_COMPONENT})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = RutValidoValidator.class)
public @interface RutValido {
    String message() default "El RUN no es válido (sin puntos ni guion y con dígito verificador correcto)";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
