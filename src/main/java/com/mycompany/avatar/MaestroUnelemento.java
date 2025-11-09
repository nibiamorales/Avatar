package com.mycompany.avatar;

public abstract class MaestroUnelemento extends Personaje {

    public MaestroUnelemento(String nombre, String tribu) {
        super(nombre, tribu);
    }

    public abstract void atacar();
}
