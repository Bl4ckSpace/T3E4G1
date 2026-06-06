package t3e4g1.procesos;

import t3e4g1.modelo.beans.personajes.*;

import java.io.*;
import java.util.ArrayList;

public class GestionArchivos {
    public Personajes leerPersonajes() throws RuntimeException {
        ArrayList<Personaje> personajes = new ArrayList<>();
        ArrayList<String> lineasInvalidas = new ArrayList<>();
        String linea;

        try (BufferedReader br = new BufferedReader(new FileReader("src/main/resources/personajes.txt"))) {
            while ((linea = br.readLine()) != null) {
                try {
                    String[] datos = linea.split("[:,]");
                    if (datos.length == Personaje.NUM_DATOS_PERSONAJE) {
                        switch (datos[3]) {
                            case "HEROE" -> personajes.add(new Heroe(datos[1], TipoPersonaje.valueOf(datos[3]),
                            Integer.parseInt(datos[5]), datos[7], Integer.parseInt(datos[9])));
                            case "SOLDADO" -> personajes.add(new Soldado(datos[1], TipoPersonaje.valueOf(datos[3]),
                            Integer.parseInt(datos[5]), datos[7], Integer.parseInt(datos[9])));
                            case "MAGO" -> {
                                if (datos[4].equals("hechizo") && datos[6].equals("usos"))
                                    personajes.add(new Mago(datos[1], TipoPersonaje.valueOf(datos[3]),
                                    Integer.parseInt(datos[5]), datos[7], Integer.parseInt(datos[9])));
                                else throw new RuntimeException("Linea enviada a errores.txt");
                            }
                            default -> throw new RuntimeException("Linea enviada a errores.txt");
                        }
                    }

                } catch (RuntimeException re) {
                    lineasInvalidas.add(linea);
                    escribirPersonajesInvalidos(lineasInvalidas);
                }
            }
        } catch (IOException ioe) {
            System.out.println("Error al leer los personajes.");
        }
        return new Personajes(personajes);
    }

    public void escribirPersonajes(ArrayList<Personaje> personajes) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("src/main/resources/personajes.ser"))) {
            oos.writeObject(personajes);
        } catch (IOException e) {
            System.out.println("Error al escribir los personajes.");
        }
    }

    private void escribirPersonajesInvalidos(ArrayList<String> lineasInvalidas) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("src/main/resources/errores.txt"))) {
            for (String linea : lineasInvalidas) {
                bw.write(linea);
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al escribir los personajes inválidos.");
        }
    }
}
