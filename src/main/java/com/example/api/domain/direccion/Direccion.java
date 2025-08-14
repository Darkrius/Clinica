package com.example.api.domain.direccion;


import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;


@AllArgsConstructor
@Embeddable
public class Direccion {
    private String calle;
    private String numero;
    private String complemento;
    private String barrio;
    private String ciudad;
    private String codigo_postal;
    private String estado;

    public Direccion(DatosDireccion direccion) {
        this.calle = direccion.calle();
        this.numero = direccion.numero();
        this.complemento = direccion.complemente();
        this.barrio = direccion.barrio();
        this.ciudad = direccion.ciudad();
        this.codigo_postal = direccion.codigo_postal();
        this.estado = direccion.estado();

    }

    public Direccion() { // Agrega explícitamente el constructor público si no usas Lombok
    }

    public void actualizarDireccion(DatosDireccion datosactdirec) {
        if (datosactdirec.calle() != null){
            this.calle = datosactdirec.calle();
        }
        if (datosactdirec.numero() != null){
            this.calle = datosactdirec.numero();
        }
        if (datosactdirec.complemente() != null){
            this.calle = datosactdirec.complemente();
        }
        if (datosactdirec.barrio() != null){
            this.calle = datosactdirec.barrio();
        }
        if (datosactdirec.ciudad() != null){
            this.calle = datosactdirec.ciudad();
        }
        if (datosactdirec.codigo_postal() != null){
            this.calle = datosactdirec.codigo_postal();
        }
        if (datosactdirec.estado() != null){
            this.calle = datosactdirec.estado();
        }
    }

    public String getCalle() {
        return calle;
    }

    public String getNumero() {
        return numero;
    }

    public String getBarrio() {
        return barrio;
    }

    public String getComplemento() {
        return complemento;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getCodigo_postal() {
        return codigo_postal;
    }

    public String getEstado() {
        return estado;
    }
}
