package com.example.api.domain.medico;

import com.example.api.domain.direccion.Direccion;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;


@AllArgsConstructor
@EqualsAndHashCode ( of = "id") //2 objetos son iguales si el id son iguales
@Table(name = "medicos")
@Entity
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private boolean activo;
    private String nombre;
    private String email;
    private String telefono;
    private String documento;

    @Enumerated (EnumType.STRING)
    private Especialidad especialidad;

    @Embedded
    private Direccion direccion;

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getDocumento() {
        return documento;
    }

    public Especialidad getEspecialidad() {
        return especialidad;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public boolean isActivo() {
        return activo;
    }

    public Medico(DatosMedico datosmedico) {
        this.id = null;
        this.activo = true;
        this.nombre = datosmedico.nombre();
        this.email = datosmedico.email();
        this.telefono = datosmedico.telefono();
        this.documento = datosmedico.documento();
        this.especialidad = datosmedico.especialidad();
        this.direccion = new Direccion(datosmedico.direccion());
    }

    public Medico() {
    }

    public void actualizar(DatosActualizacionMedico datosActualizacionMedico) {
        if (datosActualizacionMedico.nombre() != null){
            this.nombre = datosActualizacionMedico.nombre();
        }
        if (datosActualizacionMedico.telefono() != null){
            this.nombre = datosActualizacionMedico.telefono();
        }
        if (datosActualizacionMedico.datosDireccion() != null){
            this.direccion.actualizarDireccion(datosActualizacionMedico.datosDireccion());
        }
    }

    public void eliminar() {
        this.activo = false;
    }
}
