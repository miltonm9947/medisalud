package com.medisalud.utilities;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertTrue;

class CalendarioFestivosUtilTest {

    @Test
    void debeReconocerNavidad() {
        assertTrue(CalendarioFestivosUtil.festivosColombia(2026).contains(LocalDate.of(2026, 12, 25)));
    }

    @Test
    void debeReconocerFestivoTrasladado() {
        assertTrue(CalendarioFestivosUtil.festivosColombia(2026).contains(LocalDate.of(2026, 1, 12)));
    }
}
