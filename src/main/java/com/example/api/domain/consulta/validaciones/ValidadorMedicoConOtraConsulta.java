package com.example.api.domain.consulta.validaciones;

import com.example.api.domain.ValidacionException;
import com.example.api.domain.consulta.ConsultaRepository;
import com.example.api.domain.consulta.DatosReservaConsulta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class ValidadorMedicoConOtraConsulta implements ValidadorDeConsulta{


    @Autowired
    private ConsultaRepository repository;

    public void validar(DatosReservaConsulta datos){
        var medicoTieneOtraConsulta = repository.existsByMedicoIdAndFecha(datos.idMedico(),datos.fecha());
        if (medicoTieneOtraConsulta){
            throw new ValidacionException("El medico ya tiene una consulta");
        }
    }
}
