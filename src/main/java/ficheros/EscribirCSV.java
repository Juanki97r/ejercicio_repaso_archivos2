package ficheros;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.List;

import com.opencsv.CSVWriter;
import com.opencsv.bean.StatefulBeanToCsv;
import com.opencsv.bean.StatefulBeanToCsvBuilder;
import com.opencsv.exceptions.CsvDataTypeMismatchException;
import com.opencsv.exceptions.CsvRequiredFieldEmptyException;

import modelos.Pelicula;

public class EscribirCSV {
    //algunas formas de escribir csv 

    public static void escribirCsvBw(List<Pelicula> lista, String ruta){
      //con BW (osea sin libreria externa)  
        
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ruta))) {
    bw.write("id,titulo,director,genero,pais,duracion,fechaEstreno,disponible"); //el encabezdo
    bw.newLine();
    for (Pelicula p : lista) {
        bw.write(p.getId() + "," + p.getTitulo() + "," + p.getDirector()+ "," + p.getGenero()+ "," + p.getPais()+ "," + p.getDuracionMinutos()+ "," + p.getFechaEstreno()+ "," + p.isDisponible());
        bw.newLine();
    }
    } catch(Exception e){
        System.out.println("No se pudo crear el archivo csv");
    }
    }


    public static void escribirCsvOpenCsv(List<Pelicula> lista, String ruta){
        //con libreria externa open csv con bean

        try (Writer writer = new FileWriter(ruta)) {
    StatefulBeanToCsv<Pelicula> beanToCsv = new StatefulBeanToCsvBuilder<Pelicula>(writer)
            .withQuotechar(CSVWriter.NO_QUOTE_CHARACTER)
            .build();
           beanToCsv.write(lista);
      }catch(IOException |CsvDataTypeMismatchException | CsvRequiredFieldEmptyException e){
        System.out.println("No se pudo crear el archivo");
      }

    }
}
