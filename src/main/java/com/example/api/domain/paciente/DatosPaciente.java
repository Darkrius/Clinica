package com.example.api.domain.paciente;

import com.example.api.domain.direccion.DatosDireccion;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

public record DatosPaciente(@NotBlank String nombre,
                            @NotBlank String correo,
                            @NotBlank String telefono,
                            @NotBlank @Pattern(regexp = "\\d{8}") String documento,
                            @NotNull @Valid DatosDireccion datosDireccion) {


}


