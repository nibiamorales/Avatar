package com.mycompany.avatar;

import com.mycompany.avatar.interfaces.IEstratega;

public class Sokka extends Personaje implements IEstratega {
    private boolean boomerang;

    public Sokka() {
        super("Sokka", "Tribu Agua del Sur");
        this.boomerang = true;
    }

    public boolean isBoomerang() {
        return boomerang;
    }

    @Override
    public void planearBatalla() {
        System.out.println("Sokka: \"Tengo un plan brillante... y probablemente incluye mi boomerang.\"");
    }
}
