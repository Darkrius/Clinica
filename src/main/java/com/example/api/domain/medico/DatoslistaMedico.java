package com.example.api.domain.medico;


public record DatoslistaMedico(Long id,
                               String nombre,
                               String email,
                               String documento,
                               Especialidad especialidad) {

    public DatoslistaMedico(Medico medico) {
        this(
                medico.getId(),
                medico.getNombre(),
                medico.getEmail(),
                medico.getDocumento(),
                medico.getEspecialidad());
    }

}
