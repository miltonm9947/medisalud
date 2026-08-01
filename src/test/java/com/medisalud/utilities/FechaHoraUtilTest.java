package com.medisalud.utilities;

import com.medisalud.exception.ReglaNegocioException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class FechaHoraUtilTest {

    @Test
    void debeAceptarFranjaLaboral() {
        assertDoesNotThrow(() -> FechaHoraUtil.validarFranjaAtencion(
                LocalDateTime.of(2026, 8, 3, 8, 30), Set.of()));
    }

    @Test
    void debeRechazarDomingo() {
        assertThrows(ReglaNegocioException.class, () -> FechaHoraUtil.validarFranjaAtencion(
                LocalDateTime.of(2026, 8, 2, 8, 0), Set.of()));
    }

    @Test
    void debeRechazarHorarioFueraDeAtencion() {
        assertThrows(ReglaNegocioException.class, () -> FechaHoraUtil.validarFranjaAtencion(
                LocalDateTime.of(2026, 8, 3, 18, 0), Set.of()));
    }

    @Test
    void debeDetectarCancelacionTardia() {
        assertTrue(FechaHoraUtil.esCancelacionTardia(
                LocalDateTime.of(2026, 8, 3, 10, 0),
                LocalDateTime.of(2026, 8, 3, 8, 30)));
    }
}
