package com.mycompany.avatar;

import com.mycompany.avatar.interfaces.IMaestroAgua;

public class Katara extends MaestroUnelemento implements IMaestroAgua {

    private boolean collar;

    public Katara() {
        super("Katara", "Tribu Agua del Sur");
        this.collar = true;
    }

    public boolean isCollar() {
        return collar;
    }

    @Override
    public void atacar() {
        System.out.println("Katara ataca con agua!");
    }

    @Override
    public void controlarAgua() {
        System.out.println("Katara controla el agua!");
    }
}
