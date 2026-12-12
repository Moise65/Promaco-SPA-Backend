package cl.duoc.promaco;

import cl.duoc.promaco.validation.RutValidoValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

// Pruebas unitarias del algoritmo módulo 11 del RUN
class RutValidoValidatorTest {

    @Test
    void calculaElDigitoVerificador() {
        assertEquals('2', RutValidoValidator.calcularDv("19011022"));
        assertEquals('6', RutValidoValidator.calcularDv("15444777"));
    }

    @Test
    void aceptaRunCorrectos() {
        assertTrue(RutValidoValidator.esValido("190110222"));
        assertTrue(RutValidoValidator.esValido("182223336"));
    }

    @Test
    void rechazaDigitoIncorrectoPuntosOGuion() {
        assertFalse(RutValidoValidator.esValido("190110221"));
        assertFalse(RutValidoValidator.esValido("19.011.022-2"));
        assertFalse(RutValidoValidator.esValido("12345"));
    }
}
