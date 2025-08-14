package com.example.api.domain.paciente;

public record DatoslistaPaciente(Long id,
                                 String nombre,
                                 String corre,
                                 String documento) {

    public DatoslistaPaciente(Paciente paciente) {
        this(
                paciente.getId(),
                paciente.getNombre(),
                paciente.getCorreo(),
                paciente.getDocumento());
    }
}
