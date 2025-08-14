package com.example.api.domain.medico;

import com.example.api.domain.direccion.DatosDireccion;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

//no acepta valores en blanco ni nulo -- no trabaja con enum solo string
public record DatosMedico(@NotBlank String nombre,
                          @NotBlank @Email String email,
                          @NotNull String telefono,
                          @NotBlank @Pattern(regexp = "\\d{8}") String documento,
                          @NotNull Especialidad especialidad,
                          @NotNull @Valid DatosDireccion direccion)    {
}
