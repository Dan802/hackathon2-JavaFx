package com.example.javafxapp;

public class Contacto {
    String nombre;
    String apellido;
    long telefono;

    public Contacto() {
    }

    public Contacto(String nombre, String apellido, long telefono) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
    }

    //mostar datos contacto
    public String mostrar() {
        return ("\n Contacto: " +
                "\n Nombre: " +nombre +
                "\n Apellido: "+ apellido +
                "\n Telefono: " + telefono);
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public long getTelefono() {
        return telefono;
    }

    public void setTelefono(long telefono) {
        this.telefono = telefono;
    }
}

