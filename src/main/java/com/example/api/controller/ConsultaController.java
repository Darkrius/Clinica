package com.example.api.controller;


import com.example.api.domain.consulta.DatosCancelamientoConsulta;
import com.example.api.domain.consulta.DatosDetalleConsulta;
import com.example.api.domain.consulta.DatosReservaConsulta;
import com.example.api.domain.consulta.ReservaDeConsulta;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/consultas")
public class ConsultaController {

    @Autowired
    private ReservaDeConsulta reserva;




    @Transactional
    @PostMapping
    public ResponseEntity reservar (@RequestBody @Valid DatosReservaConsulta datos){
        reserva.reservar(datos);
        return ResponseEntity.ok(new DatosDetalleConsulta(null,null,null,null));
    }


    @DeleteMapping
    @Transactional
    public ResponseEntity cancelar(@RequestBody @Valid DatosCancelamientoConsulta datos) {
        reserva.cancelar(datos);
        return ResponseEntity.noContent().build();
    }
}
