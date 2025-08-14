package com.example.api.domain.consulta;


import com.example.api.domain.ValidacionException;
import com.example.api.domain.consulta.validaciones.ValidadorDeConsulta;
import com.example.api.domain.medico.Medico;
import com.example.api.domain.medico.MedicoRepository;
import com.example.api.domain.paciente.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReservaDeConsulta {

    @Autowired
    private MedicoRepository medicoRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private ConsultaRepository consultaRepository;

    @Autowired
    private List<ValidadorDeConsulta> validadores;


    public void reservar(DatosReservaConsulta datosReservaConsulta) {

        if (!pacienteRepository.existsById(datosReservaConsulta.idPaciente())){
            throw new ValidacionException("No existe un paciente con el id solicitado");
        }
        if (datosReservaConsulta.idMedico() != null  && !medicoRepository.existsById(datosReservaConsulta.idMedico())){
            throw new ValidacionException("No existe un medico con el id solicitado");
        }


        //Patron strategy
        //Principio solid (responsabilidad unica - Abierto:Cerrado - Inyeccion Dependencia)
        validadores.forEach(v -> v.validar(datosReservaConsulta));

        var medico = elegirMedico(datosReservaConsulta);
        var paciente = pacienteRepository.findById(datosReservaConsulta.idPaciente()).get();

        var consulta = new Consulta(null,medico, paciente,datosReservaConsulta.fecha(),null);

        consultaRepository.save(consulta);
    }



    private Medico elegirMedico(DatosReservaConsulta datosReservaConsulta) {
        if (datosReservaConsulta != null){
            return medicoRepository.getReferenceById(datosReservaConsulta.idMedico());

        }
        if (datosReservaConsulta.especialidad() == null){
            throw  new ValidacionException("Es necesario elegir una especialidad cuando no se elige un medico");

        }
        return medicoRepository.elegirMedioAleatorioDisponible(datosReservaConsulta.especialidad(),datosReservaConsulta.fecha());
    }

    public void cancelar(DatosCancelamientoConsulta datos) {
        if (!consultaRepository.existsById(datos.idConsulta())) {
            throw new ValidacionException("Id de la consulta informado no existe!");
        }
        var consulta = consultaRepository.getReferenceById(datos.idConsulta());
        consulta.cancelar(datos.motivo());
    }
}
