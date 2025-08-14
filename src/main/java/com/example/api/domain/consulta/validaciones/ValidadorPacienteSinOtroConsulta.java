package com.example.api.domain.consulta.validaciones;

import com.example.api.domain.ValidacionException;
import com.example.api.domain.consulta.ConsultaRepository;
import com.example.api.domain.consulta.DatosReservaConsulta;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


@Component
public class ValidadorPacienteSinOtroConsulta implements ValidadorDeConsulta {

    @Autowired
    private ConsultaRepository repository;

    public void validar(DatosReservaConsulta datos){
        var primerHorario = datos.fecha().withHour(7);
        var ultimoHorario = datos.fecha().withHour(18);
        var PacienteTieneConsulta = repository.existsByPacienteIdAndFechaBetween(datos.idPaciente(), primerHorario,ultimoHorario);
        if (PacienteTieneConsulta) {
            throw new ValidacionException("Ya tiene agendada una cita hoy");
        }

    }
}
