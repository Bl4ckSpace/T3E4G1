package t3e4g1;

import t3e4g1.modelo.beans.personajes.*;
import t3e4g1.procesos.GestionArchivos;

public class Principal {
    public static void main(String[] args) {
        GestionArchivos gestionArchivos = new GestionArchivos();

        try {
            Personajes personajes = gestionArchivos.leerPersonajes();
            gestionArchivos.escribirPersonajes(personajes.getPersonajes());
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
