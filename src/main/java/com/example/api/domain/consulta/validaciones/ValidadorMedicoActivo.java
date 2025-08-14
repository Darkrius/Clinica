package com.example.api.domain.consulta.validaciones;

import com.example.api.domain.ValidacionException;
import com.example.api.domain.consulta.DatosReservaConsulta;
import com.example.api.domain.medico.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class ValidadorMedicoActivo implements ValidadorDeConsulta{

    @Autowired
    private MedicoRepository repository;

    public void validar(DatosReservaConsulta datos){

        if (datos.idMedico() == null){
            return;
        }
        var medicoActivo = repository.findActivoById(datos.idMedico());
        if (medicoActivo){
            throw new ValidacionException("El medico no se encuentra activo");
        }
    }
}
