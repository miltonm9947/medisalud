package com.medisalud.utilities;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GeneradorFranjasUtilTest {

    @Test
    void debeGenerarVeinteFranjasParaUnDiaLaboral() {
        var franjas = GeneradorFranjasUtil.generar(
                LocalDate.of(2026, 8, 3),
                LocalDate.of(2026, 8, 3),
                Set.of());

        assertEquals(20, franjas.size());
    }

    @Test
    void debeGenerarDiezFranjasParaSabado() {
        var franjas = GeneradorFranjasUtil.generar(
                LocalDate.of(2026, 8, 8),
                LocalDate.of(2026, 8, 8),
                Set.of());

        assertEquals(10, franjas.size());
    }
}
