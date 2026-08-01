package com.medisalud.utilities;

import java.time.LocalDate;
import java.time.Month;
import java.util.HashSet;
import java.util.Set;

public final class CalendarioFestivosUtil {

    private CalendarioFestivosUtil() {
    }

    public static Set<LocalDate> festivosColombia(int anio) {
        Set<LocalDate> festivos = new HashSet<>();

        agregarFecha(festivos, anio, Month.JANUARY, 1);
        agregarFecha(festivos, anio, Month.MAY, 1);
        agregarFecha(festivos, anio, Month.JULY, 9);
        agregarFecha(festivos, anio, Month.JULY, 20);
        agregarFecha(festivos, anio, Month.AUGUST, 7);
        agregarFecha(festivos, anio, Month.DECEMBER, 8);
        agregarFecha(festivos, anio, Month.DECEMBER, 25);

        agregarFestivoTrasladable(festivos, LocalDate.of(anio, Month.JANUARY, 6));
        agregarFestivoTrasladable(festivos, LocalDate.of(anio, Month.MARCH, 19));
        agregarFestivoTrasladable(festivos, LocalDate.of(anio, Month.JUNE, 29));
        agregarFestivoTrasladable(festivos, LocalDate.of(anio, Month.AUGUST, 15));
        agregarFestivoTrasladable(festivos, LocalDate.of(anio, Month.OCTOBER, 12));
        agregarFestivoTrasladable(festivos, LocalDate.of(anio, Month.NOVEMBER, 1));
        agregarFestivoTrasladable(festivos, LocalDate.of(anio, Month.NOVEMBER, 11));

        LocalDate pascua = calcularPascua(anio);
        festivos.add(pascua.minusDays(3));
        festivos.add(pascua.minusDays(2));
        festivos.add(pascua.plusDays(43));
        festivos.add(pascua.plusDays(64));
        festivos.add(pascua.plusDays(71));

        return festivos;
    }

    private static void agregarFecha(Set<LocalDate> festivos, int anio, Month mes, int dia) {
        festivos.add(LocalDate.of(anio, mes, dia));
    }

    private static void agregarFestivoTrasladable(Set<LocalDate> festivos, LocalDate fecha) {
        if (fecha.getDayOfWeek().getValue() == 1) {
            festivos.add(fecha);
        } else {
            festivos.add(fecha.plusDays(8L - fecha.getDayOfWeek().getValue()));
        }
    }

    private static LocalDate calcularPascua(int anio) {
        int a = anio % 19;
        int b = anio / 100;
        int c = anio % 100;
        int d = b / 4;
        int e = b % 4;
        int f = (b + 8) / 25;
        int g = (b - f + 1) / 3;
        int h = (19 * a + b - d - g + 15) % 30;
        int i = c / 4;
        int k = c % 4;
        int l = (32 + 2 * e + 2 * i - h - k) % 7;
        int m = (a + 11 * h + 22 * l) / 451;
        int mes = (h + l - 7 * m + 114) / 31;
        int dia = ((h + l - 7 * m + 114) % 31) + 1;
        return LocalDate.of(anio, mes, dia);
    }
}
