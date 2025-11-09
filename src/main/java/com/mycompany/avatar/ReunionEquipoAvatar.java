package com.mycompany.avatar;

import com.mycompany.avatar.interfaces.*;
import java.util.ArrayList;
import java.util.List;

public class ReunionEquipoAvatar {

    public static void main(String[] args) {

        List<Personaje> equipoAvatar =new ArrayList<>();

        Aang aang = new Aang();
        Katara katara = new Katara();
        Sokka sokka = new Sokka();
        Toph toph = new Toph();
        Zuko zuko = new Zuko();
        Iroh iroh = new Iroh();

        aang.setEstadoAvatar(true);

        equipoAvatar.add(aang);
        equipoAvatar.add(katara);
        equipoAvatar.add(sokka);
        equipoAvatar.add(toph);
        equipoAvatar.add(zuko);
        equipoAvatar.add(iroh);

        for (Personaje p : equipoAvatar) {
            System.out.println("======================================");
            p.presentarse();

            if (p instanceof MaestroUnelemento) {
                ((MaestroUnelemento) p).atacar();
            }

            if (p instanceof IEstratega) {
                ((IEstratega) p).planearBatalla();
            }

            if (p instanceof ISabio) {
                ((ISabio) p).darConsejoFilosofico();
            }

            if (p instanceof IMaestroAgua) {
                ((IMaestroAgua) p).controlarAgua();
            }

            if (p instanceof IMaestroAire) {
                ((IMaestroAire) p).controlarAire();
            }

            if (p instanceof IMaestroFuego) {
                ((IMaestroFuego) p).controlarFuego();
            }

            if (p instanceof IMaestroTierra) {
                ((IMaestroTierra) p).controlarTierra();
            }
        }

        System.out.println("======================================");
        System.out.println("Fin de la reunión del Equipo Avatar.");
    }
}
