package com.example.api.domain.consulta;

import com.example.api.domain.medico.Especialidad;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

//future solo acepta fechas posteriores a la fecha local

public record DatosReservaConsulta(
        Long idMedico,
        @NotNull Long idPaciente,
        @NotNull @Future LocalDateTime fecha,
        Especialidad especialidad
        ) {
}
