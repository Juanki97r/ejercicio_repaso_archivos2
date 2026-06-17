package ficheros;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import com.opencsv.CSVReader;
import com.opencsv.bean.CsvToBean;
import com.opencsv.bean.CsvToBeanBuilder;

import modelos.Pelicula;

public class LeerCSV {
    
    public static List<Pelicula> leerArchivo(String ruta){
       //leere con CSV con los metodos aparte para pasear las fechas y booleanos
        List<Pelicula> listaPeliculas = new ArrayList<>();

        try(CSVReader lector = new CSVReader(new FileReader(ruta))){

            CsvToBean<Pelicula> csvToBean = new CsvToBeanBuilder(lector).withType(Pelicula.class).withIgnoreLeadingWhiteSpace(true).build();

            return csvToBean.parse();



        }catch(IOException ioe){
            System.out.println("No se pudo leer el archivo");
        }
        
        return listaPeliculas;

    }
     // POR SI HACE FALTA QUE NO SE RAYE CON LAS TILDES Y LAS Ñ USAR ESTE CONSTRUCTOR CON EL UTF_8
    // try (Reader reader = new InputStreamReader(new FileInputStream(ruta), StandardCharsets.UTF_8)) {
    // CsvToBean<Pelicula> csvToBean = new CsvToBeanBuilder<Pelicula>(reader)
    //         .withType(Pelicula.class)
    //         .withIgnoreLeadingWhiteSpace(true)
    //         .build();
    //   return csvToBean.parse();
}

