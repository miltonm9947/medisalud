package com.medisalud.utilities;

import com.medisalud.exception.ReglaNegocioException;

import java.time.*;
import java.util.Set;

public final class FechaHoraUtil {

    private static final LocalTime INICIO_SEMANA = LocalTime.of(8, 0);
    private static final LocalTime FIN_SEMANA = LocalTime.of(18, 0);
    private static final LocalTime FIN_SABADO = LocalTime.of(13, 0);

    private FechaHoraUtil() {
    }

    public static void validarFranjaAtencion(LocalDateTime fechaHora, Set<LocalDate> festivos) {
        if (fechaHora == null) {
            throw new ReglaNegocioException("La fecha y hora son obligatorias.");
        }

        LocalDate fecha = fechaHora.toLocalDate();
        DayOfWeek dia = fecha.getDayOfWeek();
        LocalTime hora = fechaHora.toLocalTime();

        if (festivos.contains(fecha) || dia == DayOfWeek.SUNDAY) {
            throw new ReglaNegocioException("El médico no atiende en la fecha indicada.");
        }

        LocalTime limite = dia == DayOfWeek.SATURDAY ? FIN_SABADO : FIN_SEMANA;
        if (dia == DayOfWeek.SATURDAY || (dia.getValue() >= 1 && dia.getValue() <= 5)) {
            if (hora.isBefore(INICIO_SEMANA) || !hora.isBefore(limite) || hora.getMinute() % 30 != 0 || hora.getSecond() != 0 || hora.getNano() != 0) {
                throw new ReglaNegocioException("La cita debe estar en una franja laboral de 30 minutos.");
            }
            return;
        }

        throw new ReglaNegocioException("El médico no atiende en la fecha indicada.");
    }

    public static boolean esCancelacionTardia(LocalDateTime fechaCita, LocalDateTime fechaCancelacion) {
        return Duration.between(fechaCancelacion, fechaCita).compareTo(Duration.ofHours(2)) < 0;
    }
}
