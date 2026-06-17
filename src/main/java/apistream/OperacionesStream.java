package apistream;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.apache.commons.collections.OrderedBidiMap;

import modelos.Pelicula;

public class OperacionesStream {
    
    public static Map<String,List<Pelicula>> peliculasPorGenero(List<Pelicula> lista){

        return lista.stream().collect(Collectors.groupingBy(Pelicula::getGenero));
        
    }

    public static Map<String, Double> duracionMediaPorPais (List<Pelicula> lista){

        return lista.stream().collect(Collectors.groupingBy(Pelicula::getPais,Collectors.averagingDouble(Pelicula::getDuracionMinutos)));
    }

    public static List<String> titulosDisponiblesPorFecha(List<Pelicula> lista){

        return lista.stream().filter(p -> p.isDisponible()==true).sorted(Comparator.comparing(Pelicula::getFechaEstreno)).map(Pelicula::getTitulo).collect(Collectors.toList());
    }

    public static Map<String, Optional<Pelicula>> peliculaMasLargaPorGenero(List<Pelicula> lista){
        return lista.stream().collect(Collectors.groupingBy(Pelicula::getGenero, Collectors.maxBy(Comparator.comparing(Pelicula::getDuracionMinutos))));
    }

    public static Map<String, Long> conteoPorPais(List<Pelicula> lista){
        return lista.stream().collect(Collectors.groupingBy(Pelicula::getPais, Collectors.counting()));
    }
}
