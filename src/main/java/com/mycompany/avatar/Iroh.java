package com.mycompany.avatar;

import com.mycompany.avatar.interfaces.IMaestroFuego;
import com.mycompany.avatar.interfaces.ISabio;

public class Iroh extends MaestroUnelemento implements IMaestroFuego, ISabio {

    public Iroh() {
        super("Iroh", "Nación del Fuego");
    }

    @Override
    public void atacar() {
        System.out.println("Iroh ataca con fuego controlado y preciso, incluso puede redirigir relámpagos.");
    }

    @Override
    public void controlarFuego() {
        System.out.println("Iroh controla el fuego con calma y sabiduría interior.");
    }

    @Override
    public void darConsejoFilosofico() {
        System.out.println("Iroh: \"A veces, el mejor modo de resolver tus propios problemas es ayudar a alguien más.\"");
    }
}
