package com.mycompany.avatar;

import com.mycompany.avatar.interfaces.IMaestroTierra;

public class Toph extends MaestroUnelemento implements IMaestroTierra {

    public Toph() {
        super("Toph", "Reino Tierra");
    }

    @Override
    public void atacar() {
        System.out.println("Toph ataca lanzando rocas gigantes desde el suelo.");
    }

    @Override
    public void controlarTierra() {
        System.out.println("Toph controla la tierra usando la vibración del suelo, incluso puede hacer metalcontrol.");
    }
}
