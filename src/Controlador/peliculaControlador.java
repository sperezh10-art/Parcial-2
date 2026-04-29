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
import DAO.peliculaDao:

public class peliculaControlador {
    private final peliculaControlador controlador = new peliculaControlador();

    
    public boolean insertar(Pelicula pel) {
        peliculaDao pel = new peliculaDao(id, titulo,director,estreno,duracion,genero,idioma,descripcion,recaudacioncarnet,stock);
        return DAO.guardar(pel);
    }
    
}
