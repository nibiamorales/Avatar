package com.mycompany.avatar;

import com.mycompany.avatar.interfaces.IMaestroFuego;

public class Zuko extends MaestroUnelemento implements IMaestroFuego {

    private boolean tieneCicatriz;

    public Zuko() {
        super("Zuko", "Nación del Fuego");
        this.tieneCicatriz = true;
    }

    public boolean isTieneCicatriz() {
        return tieneCicatriz;
    }

    @Override
    public void atacar() {
        System.out.println("Zuko ataca con un poderoso golpe de fuego.");
    }

    @Override
    public void controlarFuego() {
        System.out.println("Zuko controla el fuego con determinación y disciplina.");
    }
}
