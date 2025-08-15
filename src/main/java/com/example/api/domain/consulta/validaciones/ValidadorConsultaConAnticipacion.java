package com.example.api.domain.consulta.validaciones;

import com.example.api.domain.ValidacionException;
import com.example.api.domain.consulta.DatosReservaConsulta;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;

@Component
public class ValidadorConsultaConAnticipacion implements ValidadorDeConsulta{

    public void validar(DatosReservaConsulta datos){
        var fechaConsulta = datos.fecha();
        var ahora = LocalDateTime.now();
        //Duration.between compara 2 fechas
        var diferenciaEnMinutos = Duration.between(ahora , fechaConsulta).toMinutes();
        if (diferenciaEnMinutos < 30 ) {
            throw new ValidacionException("Las citas deben ser con un minimo de 30 minutos");
        }

        }
    }

