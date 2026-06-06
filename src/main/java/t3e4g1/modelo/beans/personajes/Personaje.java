package t3e4g1.modelo.beans.personajes;

import java.io.Serial;
import java.io.Serializable;

public abstract class Personaje implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;
    public static final int NUM_DATOS_PERSONAJE = 10;

    private String nombre;
    private TipoPersonaje tipoPersonaje;
    private int numVidas;

    public Personaje(String nombre, TipoPersonaje tipoPersonaje, int numVidas) {
        this.nombre = nombre;
        this.tipoPersonaje = tipoPersonaje;
        this.numVidas = numVidas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoPersonaje getTipoPersonaje() {
        return tipoPersonaje;
    }

    public void setTipoPersonaje(TipoPersonaje tipoPersonaje) {
        this.tipoPersonaje = tipoPersonaje;
    }

    public int getNumVidas() {
        return numVidas;
    }

    public void setNumVidas(int numVidas) {
        this.numVidas = numVidas;
    }

}
