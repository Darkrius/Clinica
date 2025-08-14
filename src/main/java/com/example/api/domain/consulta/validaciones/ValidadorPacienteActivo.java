package com.example.api.domain.consulta.validaciones;

import com.example.api.domain.ValidacionException;
import com.example.api.domain.consulta.DatosReservaConsulta;
import com.example.api.domain.paciente.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class ValidadorPacienteActivo implements ValidadorDeConsulta{

    @Autowired
    private PacienteRepository repository;

    public void validar(DatosReservaConsulta datos){
        var pacienteActivo = repository.findActivoById(datos.idPaciente());
        if (pacienteActivo){
            throw new ValidacionException("El paciente no puede reservar");
        }
    }
}
