package t3e4g1.modelo.beans.personajes;

public class Soldado extends Personaje{
    private String arma;
    private int potencia;
    public Soldado(String nombre, TipoPersonaje tipoPersonaje, int numVidas, String arma, int potencia) {
        super(nombre, tipoPersonaje, numVidas);
        this.arma = arma;
        this.potencia = potencia;
    }

    public String getArma() {
        return arma;
    }

    public void setArma(String arma) {
        this.arma = arma;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    @Override
    public String toString() {
        return "nombre:"+getNombre()+",tipo:"+getTipoPersonaje()+
            ",vidas:"+getNumVidas()+",arma:"+arma+",potencia:"+potencia;
    }
}
