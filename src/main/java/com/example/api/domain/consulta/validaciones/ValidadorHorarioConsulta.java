package com.example.api.domain.consulta.validaciones;

import com.example.api.domain.ValidacionException;
import com.example.api.domain.consulta.DatosReservaConsulta;
import org.springframework.stereotype.Component;

import java.time.DayOfWeek;

@Component
public class ValidadorHorarioConsulta implements ValidadorDeConsulta{

    public void validar(DatosReservaConsulta datos){
        var fechaConsulta = datos.fecha();
        //el getdayofweek nos permite ver el dia de la consulta
        var domingo = fechaConsulta.getDayOfWeek().equals(DayOfWeek.SUNDAY);
        //getHour es de la hora
        var horarioAntesDeApertura = fechaConsulta.getHour() < 7;
        var horarioDespuesDeCierre = fechaConsulta.getHour() > 18;

        
        if (domingo || horarioAntesDeApertura || horarioDespuesDeCierre){
            throw new ValidacionException("No se puede programar una cita en este horario");
        }
    }


}
