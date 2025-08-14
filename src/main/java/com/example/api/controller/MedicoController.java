package com.example.api.controller;

import com.example.api.domain.medico.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/medicos")
public class MedicoController {


    @Autowired
    private MedicoRepository medicoRepository;

    @Transactional
    @PostMapping
    public void registrar(@RequestBody @Valid DatosMedico datosmedico){
        medicoRepository.save(new Medico(datosmedico));
    }


    //el to list es necesario ya que trabajamos con una lista
    @GetMapping()
    public Page<DatoslistaMedico> listar(@PageableDefault(size = 10, sort = {"nombre"}) Pageable pageable){
      return medicoRepository.findAllByActivoTrue(pageable)
              .map(DatoslistaMedico::new);
    }

    @Transactional
    @PutMapping
    public void actualizar (@RequestBody @Valid DatosActualizacionMedico datosActualizacionMedico){
        var medico = medicoRepository.getReferenceById(datosActualizacionMedico.id());
        medico.actualizar(datosActualizacionMedico);

    }


    @Transactional
    @DeleteMapping("/{id}")
    public void eliminar (@PathVariable Long id){
         var medico = medicoRepository.getReferenceById(id);
         medico.eliminar();
    }

    @GetMapping("/{id}")
    public ResponseEntity detallar (@PathVariable Long id){
        var medico = medicoRepository.getReferenceById(id);
        medico.eliminar();

        return ResponseEntity.ok(new DatosDetalleMedico(medico));
    }



}
