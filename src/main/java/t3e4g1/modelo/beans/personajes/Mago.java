package t3e4g1.modelo.beans.personajes;

public class Mago extends Personaje{
    private String hechizo;
    private int usos;

    public Mago(String nombre, TipoPersonaje tipoPersonaje, int numVidas, String hechizo, int usos) {
        super(nombre, tipoPersonaje, numVidas);
        this.hechizo = hechizo;
        this.usos = usos;
    }

    public String getHechizo() {
        return hechizo;
    }

    public void setHechizo(String hechizo) {
        this.hechizo = hechizo;
    }

    public int getUsos() {
        return usos;
    }

    public void setUsos(int usos) {
        this.usos = usos;
    }

    @Override
    public String toString() {
        return "nombre:"+getNombre()+",tipo:"+getTipoPersonaje()+
            ",vidas:"+getNumVidas()+",hechizo:"+hechizo+",usos:"+usos;
    }
}
