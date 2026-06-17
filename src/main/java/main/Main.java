package main;

import java.util.List;
import java.util.Map;

import apistream.OperacionesStream;
import modelos.Pelicula;
import ficheros.EscribirCSV;
import ficheros.EscribirJSON;
import ficheros.LeerCSV;

public class Main {
    public static void main(String[] args) {
        List<Pelicula> listaPeliculas = LeerCSV.leerArchivo("peliculas.csv");

        listaPeliculas.forEach(System.out::println);

       // EscribirJSON.escribirArchivo("peliculas.json", listaPeliculas);
        System.out.println("----------------------------------");
       Map<String,List<Pelicula>> pelisPorGenero = OperacionesStream.peliculasPorGenero(listaPeliculas);
       
       pelisPorGenero.forEach((key,value)->{
        System.out.println("Género: "+ key + " ,Películas: "+ value);
       });

       System.out.println("----------------------");

       OperacionesStream.duracionMediaPorPais(listaPeliculas).forEach((key,value)->{
        System.out.println("País: " +key+" , Duración: "+value+" minutos");
       });

       System.out.println("-----------------------");

       OperacionesStream.titulosDisponiblesPorFecha(listaPeliculas).forEach(System.out::println);

       OperacionesStream.conteoPorPais(listaPeliculas).forEach((pais,veces)->{
        System.out.println("Pais: "+pais+" ,Veces: "+veces);
       });

       // resto de operaciones en su clase pero no los he llamado

       //probamos a escribir un csv
       //EscribirCSV.escribirCsvBw(listaPeliculas, "peliculas_prueba.csv"); FUNCIONA

       EscribirCSV.escribirCsvOpenCsv(listaPeliculas, "peliculas_prueba2.csv"); //funciona pero escribe las columnas por orden alfabetico
    }

    
}