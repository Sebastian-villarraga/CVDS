package edu.eci.cvds.patterns.archetype.pagotest;


import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

import edu.eci.cvds.patterns.archetype.pago.fechaValidator;

class FechaValidatorTest {

    @Test
    void testFechaValida() {
        // Prueba con una fecha válida
        assertTrue(fechaValidator.validarFecha("25-12-2023"));
    }

    @Test
    void testFechaInvalidaFormatoIncorrecto() {
        // Prueba con una fecha en un formato incorrecto
        assertFalse(fechaValidator.validarFecha("2023-12-25"));
    }

    @Test
    void testFechaInvalidaDiaIncorrecto() {
        // Prueba con una fecha con un día inválido (32 no es un día válido)
        assertFalse(fechaValidator.validarFecha("32-12-2023"));
    }

    @Test
    void testFechaInvalidaMesIncorrecto() {
        // Prueba con una fecha con un mes inválido (13 no es un mes válido)
        assertFalse(fechaValidator.validarFecha("25-13-2023"));
    }

    @Test
    void testFechaInvalidaFechaNoExistente() {
        // Prueba con una fecha no existente (29 de febrero en un año no bisiesto)
        assertFalse(fechaValidator.validarFecha("29-02-2023"));
    }

    @Test
    void testFechaVacia() {
        // Prueba con una cadena vacía
        assertFalse(fechaValidator.validarFecha(""));
    }

    @Test
    void testFechaNull() {
        // Prueba con un valor null
        assertFalse(fechaValidator.validarFecha(null));
    }
}
