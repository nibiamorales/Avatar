package com.mycompany.avatar;

public class Personaje {
    protected String nombre;
    protected String nacion;
    protected String estadoDeAnimo;

    public Personaje(String nombre, String tribu) {
        this.nombre = nombre;
        this.nacion = tribu;
        this.estadoDeAnimo = "neutral";
    }

    public String getNombre() {
        return nombre;
    }

    public String getNacion() {
        return nacion;
    }

    // Método que pide la tarea
    public void presentarse() {
        System.out.println("Hola, mi nombre es " + nombre +
                ", pertenezco a la " + nacion +
                " y estoy " + estadoDeAnimo + ".");
    }

    // Por compatibilidad con tu código anterior
    public void Presentar() {
        presentarse();
    }

    @Override
    public String toString() {
        return "Personaje{" +
                "nombre='" + nombre + '\'' +
                ", tribu='" + nacion + '\'' +
                '}';
    }
}
