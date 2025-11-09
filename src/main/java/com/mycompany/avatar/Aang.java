package com.mycompany.avatar;

import com.mycompany.avatar.interfaces.IMaestroAgua;
import com.mycompany.avatar.interfaces.IMaestroAire;
import com.mycompany.avatar.interfaces.IMaestroFuego;
import com.mycompany.avatar.interfaces.IMaestroTierra;

public class Aang extends Personaje implements IMaestroAire, IMaestroAgua, IMaestroFuego, IMaestroTierra {
    private boolean estadoAvatar;

    public Aang() {
        super("Aang", "Nómadas Aire");
        this.estadoAvatar = false;
    }

    @Override
    public void controlarAgua() {
        if (estadoAvatar) {
            System.out.println("Aang ataca con agua!");
        } else {
            System.out.println("Aang controla el agua!");
        }
    }

    @Override
    public void controlarAire() {
        if (estadoAvatar) {
            System.out.println("Aang ataca con aire!");
        } else {
            System.out.println("Aang controla el aire!");
        }
    }

    @Override
    public void controlarFuego() {
        if (estadoAvatar) {
            System.out.println("Aang ataca con fuego!");
        } else {
            System.out.println("Aang controla el fuego!");
        }
    }

    @Override
    public void controlarTierra() {
        if (estadoAvatar) {
            System.out.println("Aang ataca con tierra!");
        } else {
            System.out.println("Aang controla la tierra!");
        }
    }

    public void setEstadoAvatar(boolean estadoAvatar) {
        this.estadoAvatar = estadoAvatar;
    }
}
