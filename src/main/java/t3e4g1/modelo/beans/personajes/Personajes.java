package t3e4g1.modelo.beans.personajes;

import java.io.Serializable;
import java.util.ArrayList;

public class Personajes implements Serializable {
    private ArrayList<Personaje> personajes;

    public Personajes(ArrayList<Personaje> personajes) {
        this.personajes = personajes;
    }

    public ArrayList<Personaje> getPersonajes() {
        return personajes;
    }
}
