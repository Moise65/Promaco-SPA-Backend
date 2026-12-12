package cl.duoc.promaco.dto;

import cl.duoc.promaco.validation.RutValido;
import jakarta.validation.constraints.Past;
import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

// Datos para crear una cuenta de cliente desde la tienda
public record RegistroRequest(
        @NotBlank(message = "El nombre es obligatorio") String nombre,
        @NotBlank(message = "Los apellidos son obligatorios") String apellidos,
        @NotBlank(message = "El RUN es obligatorio") @RutValido String rut,
        @NotBlank(message = "El correo es obligatorio") @Email(message = "El correo no es válido") String correo,
        @NotBlank(message = "La contraseña es obligatoria")
        @Size(min = 4, max = 10, message = "La contraseña debe tener entre 4 y 10 caracteres") String clave,
        String region,
        String comuna,
        @Size(max = 300, message = "La dirección admite máximo 300 caracteres") String direccion,
        @Past(message = "La fecha de nacimiento debe ser anterior a hoy") LocalDate fechaNacimiento) {
}
