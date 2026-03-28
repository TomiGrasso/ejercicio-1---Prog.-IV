package com.practicos.ejercicio1.models;

public class Plato {

    private Long nroPlato;
    private String nombre;
    private double precio;
    private String descripcion;

    public Plato() {
    }

    public Plato(Long nroPlato, String nombre, double precio, String descripcion) {
        this.nroPlato = nroPlato;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    public Long getNroPlato() {
        return nroPlato;
    }

    public void setNroPlato(Long nroPlato) {
        this.nroPlato = nroPlato;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
