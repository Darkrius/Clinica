package com.example.api.controller;

import com.example.api.domain.paciente.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pacientes")
public class PacienteController {

    @Autowired
    PacienteRepository pacienteRepository;



    @PostMapping
    @Transactional
    public void registrarPaciente(@RequestBody @Valid DatosPaciente datosPaciente){
        pacienteRepository.save(new Paciente(datosPaciente));
    }


    @GetMapping
    public Page<DatoslistaPaciente> listarPaciente (@PageableDefault(size = 10, sort = {"nombre"}) Pageable pageable){
        return pacienteRepository.findAllByActivoTrue(pageable)
                .map(DatoslistaPaciente::new);
    }


    @Transactional
    @PutMapping
    public void actualizarPaciente(@RequestBody @Valid DatosActualizarPaciente datosActualizarPaciente){
        var paciente = pacienteRepository.getReferenceById(datosActualizarPaciente.id());
        paciente.actualizar(datosActualizarPaciente);

    }

    @Transactional
    @DeleteMapping("/{id}")
    public void eliminarPaciente(@PathVariable Long id){
        var paciente = pacienteRepository.getReferenceById(id);
        paciente.eliminar();
    }
}
