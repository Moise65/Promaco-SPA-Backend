package cl.duoc.promaco.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

// Algoritmo módulo 11 del RUN chileno.
// El campo es opcional: si viene vacío, lo valida @NotBlank (cuando corresponde).
public class RutValidoValidator implements ConstraintValidator<RutValido, String> {

    @Override
    public boolean isValid(String rut, ConstraintValidatorContext context) {
        if (rut == null || rut.isBlank()) return true;
        return esValido(rut);
    }

    public static boolean esValido(String rut) {
        String valor = rut.trim().toUpperCase();
        if (!valor.matches("^[0-9]{6,8}[0-9K]$")) return false; // 7 a 9 caracteres, sin puntos ni guion
        String cuerpo = valor.substring(0, valor.length() - 1);
        char dv = valor.charAt(valor.length() - 1);
        return dv == calcularDv(cuerpo);
    }

    public static char calcularDv(String cuerpo) {
        int suma = 0;
        int multiplicador = 2;
        for (int i = cuerpo.length() - 1; i >= 0; i--) {
            suma += Character.getNumericValue(cuerpo.charAt(i)) * multiplicador;
            multiplicador = multiplicador == 7 ? 2 : multiplicador + 1;
        }
        int resto = 11 - (suma % 11);
        if (resto == 11) return '0';
        if (resto == 10) return 'K';
        return (char) ('0' + resto);
    }
}
