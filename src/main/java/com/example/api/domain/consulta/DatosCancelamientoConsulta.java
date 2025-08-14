package com.example.api.domain.consulta;

import jakarta.validation.constraints.NotNull;

public record DatosCancelamientoConsulta(@NotNull
                                         Long idConsulta,
                                         @NotNull
                                         MotivoCancelamiento motivo) {
}
