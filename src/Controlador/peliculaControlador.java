/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;

/**
 *
 * @author UMG
 */
import conexion.CreateConnection;
import Modelo.Pelicula;
import java.sql.*;
import DAO.peliculaDao;

public class peliculaControlador {
    private final peliculaControlador controlador = new peliculaControlador();

    
    public Pelicula insertar(Pelicula pel) {
        peliculaDao dao = new peliculaDao(id, titulo, director, estreno, duracion, genero, idioma, descripcion, recaudacion, carnet, stock );
        return dao.guardar(pel);
    }
    
    public Pelicula eliminar(int id) {
        return DAO.eliminar(id);
    }
    
    public Pelicula actualizar(Pelicula pel) {
        peliculaDao dao = new peliculaDao(int id, String titulo, String director, int estreno, int duracion, String genero, String idioma, String descripcion, double recaudacion, String carnet, int stock );
        return dao.actualizar(pel);
    }
    
}
