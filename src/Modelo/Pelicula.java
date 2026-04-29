/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author UMG
 */
public class Pelicula {
    public int id;
    public String titulo;
    public String director;
    public int estreno;
    public int duracion;
    public String genero;
    public String idioma;
    public String descripcion;
    public Double recaudacion;
    public String carnet;
    public int stock;

    public Pelicula() {
        this.id = 0;
        this.titulo = "";
        this.director = "";
        this.estreno = 0;
        this.duracion = 0;
        this.genero = "";
        this.idioma = "";
        this.descripcion = "";
        this.recaudacion = 0.0;
        this.carnet = "";
        this.stock = 0;
    }
    
    
    
    public Pelicula(int id, String titulo, String director, int estreno, int duracion, String genero, String idioma, String descripcion, Double recaudacion, String carnet, int stock) {
        this.id = id;
        this.titulo = titulo;
        this.director = director;
        this.estreno = estreno;
        this.duracion = duracion;
        this.genero = genero;
        this.idioma = idioma;
        this.descripcion = descripcion;
        this.recaudacion = recaudacion;
        this.carnet = carnet;
        this.stock = stock;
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

    public int getEstreno() {
        return estreno;
    }

    public void setEstreno(int estreno) {
        this.estreno = estreno;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getRecaudacion() {
        return recaudacion;
    }

    public void setRecaudacion(Double recaudacion) {
        this.recaudacion = recaudacion;
    }

    public String getCarnet() {
        return carnet;
    }

    public void setCarnet(String carnet) {
        this.carnet = carnet;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }
    
    
    
    
    
}
