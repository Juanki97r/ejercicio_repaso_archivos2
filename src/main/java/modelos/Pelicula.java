package modelos;

import java.time.LocalDate;

import com.opencsv.bean.CsvBindByName;
import com.opencsv.bean.CsvCustomBindByName;

import ficheros.ConvertidorBooleano;
import ficheros.ConvertidorLocalDate;

public class Pelicula {
    
    @CsvBindByName(column = "id")
    private int id;
    @CsvBindByName(column = "titulo")
    private String titulo;
    @CsvBindByName(column = "director")
    private String director;
    @CsvBindByName(column = "genero")
    private String genero;
    @CsvBindByName(column = "pais")
    private String pais;
    @CsvBindByName(column = "duracion")
    private int duracionMinutos;

    @CsvCustomBindByName(column = "fechaEstreno", converter = ConvertidorLocalDate.class)
    private LocalDate fechaEstreno;

    @CsvCustomBindByName(column = "disponible" , converter = ConvertidorBooleano.class)
    private boolean disponible;
    
    public Pelicula(int id, String titulo, String director, String genero, String pais, int duracionMinutos,
            LocalDate fechaEstreno, boolean disponible) {
        this.id = id;
        this.titulo = titulo;
        this.director = director;
        this.genero = genero;
        this.pais = pais;
        this.duracionMinutos = duracionMinutos;
        this.fechaEstreno = fechaEstreno;
        this.disponible = disponible;
    }
    
    public Pelicula(){

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(int duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public LocalDate getFechaEstreno() {
        return fechaEstreno;
    }

    public void setFechaEstreno(LocalDate fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + id;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Pelicula other = (Pelicula) obj;
        if (id != other.id)
            return false;
        return true;
    }

    @Override
    public String toString() {
        return "Pelicula [id=" + id + ", titulo=" + titulo + ", director=" + director + ", genero=" + genero + ", pais="
                + pais + ", duracionMinutos=" + duracionMinutos + ", fechaEstreno=" + fechaEstreno + ", disponible="
                + disponible + "]";
    }

    
    

}
