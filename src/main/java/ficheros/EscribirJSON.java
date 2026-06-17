package ficheros;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

import modelos.Pelicula;

public class EscribirJSON {
    
    public static void escribirArchivo(String ruta, List<Pelicula> lista){
        
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta))) {

            escritor.write("[");
            escritor.newLine();

            for (int i = 0; i < lista.size(); i++) {

                Pelicula p = lista.get(i);

                String objeto = "  {\n" +
                        "    \"id\": " + p.getId() + ",\n" +
                        "    \"titulo\": \"" + p.getTitulo() + "\",\n" +
                        "    \"director\": \"" + p.getDirector() + "\",\n" +
                        "    \"genero\": \"" + p.getGenero() + "\",\n" +
                        "    \"pais\": \"" + p.getPais() + "\",\n" +
                        "    \"duracion\": " + p.getDuracionMinutos() + ",\n" +
                        "    \"fechaEstreno\": \"" + p.getFechaEstreno() + "\",\n" +
                        "    \"disponible\": " + p.isDisponible() + "\n" +
                        "  }";

                escritor.write(objeto);

                // Solo poner coma entre elementos, NO después del último
                if (i < lista.size() - 1)
                    escritor.write(",");
                escritor.newLine();

            }

            escritor.write("]");
            escritor.newLine();

        } catch (IOException ioe) {
            System.out.println("no se pudo crear el archivo");
        }

    }

    }

