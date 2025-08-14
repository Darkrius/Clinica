package com.example.api.domain.paciente;

import com.example.api.domain.direccion.Direccion;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;

@AllArgsConstructor
@EqualsAndHashCode( of = "id") //2 objetos son iguales si el id son iguales
@Entity
@Table (name = "pacientes")
public class Paciente {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    private boolean activo;

    private String nombre;

    private String correo;

    private String telefono;

    private String documento;

    @Embedded
    private Direccion direccion;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }


    public Paciente(DatosPaciente datosPaciente) {
        this.nombre = datosPaciente.nombre();
        this.activo = true;
        this.correo = datosPaciente.correo();
        this.telefono = datosPaciente.telefono();
        this.documento = datosPaciente.documento();
        this.direccion = new Direccion(datosPaciente.datosDireccion());
    }

    public Paciente() {
    }

    public void actualizar(DatosActualizarPaciente datosActualizarPaciente) {
        if (datosActualizarPaciente.nombre() != null){
            this.nombre = datosActualizarPaciente.nombre();
        }
        if (datosActualizarPaciente.telefono() != null){
            this.nombre = datosActualizarPaciente.telefono();
        }
        if (datosActualizarPaciente.datosDireccion() != null){
            this.direccion.actualizarDireccion(datosActualizarPaciente.datosDireccion());
        }



    }

    public void eliminar() {
        this.activo = false;
    }
}
