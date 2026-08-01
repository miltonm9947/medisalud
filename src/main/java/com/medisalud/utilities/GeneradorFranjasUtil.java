package com.medisalud.utilities;

import com.medisalud.dto.FranjaDisponibleResponse;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public final class GeneradorFranjasUtil {

    private GeneradorFranjasUtil() {
    }

    public static List<FranjaDisponibleResponse> generar(
            LocalDate inicio, LocalDate fin, Set<LocalDate> festivos) {

        List<FranjaDisponibleResponse> franjas = new ArrayList<>();

        for (LocalDate fecha = inicio; !fecha.isAfter(fin); fecha = fecha.plusDays(1)) {
            if (festivos.contains(fecha) || fecha.getDayOfWeek().getValue() == 7) {
                continue;
            }

            LocalTime limite = fecha.getDayOfWeek().getValue() == 6
                    ? LocalTime.of(13, 0)
                    : LocalTime.of(18, 0);

            for (LocalTime hora = LocalTime.of(8, 0); hora.isBefore(limite); hora = hora.plusMinutes(30)) {
                franjas.add(new FranjaDisponibleResponse(
                        LocalDateTime.of(fecha, hora),
                        LocalDateTime.of(fecha, hora.plusMinutes(30))
                ));
            }
        }

        return franjas;
    }
}
