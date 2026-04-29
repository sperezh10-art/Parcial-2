/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

/**
 *
 * @author UMG
 */
import conexion.CreateConnection;
import Modelo.Pelicula;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class peliculaDao {
    private final CreateConnection connFactory = new CreateConnection();

    public List<Pelicula> obtenerTodos() {
        List<Pelicula> lista = new ArrayList<>();
        String sql = "SELECT * from pelicula";

        try (Connection conn = connFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery() ) {

            while (rs.next()) {
                Pelicula pel = new Pelicula() {
                    
                    
                 
                    
                    
                    
                    
                };
                lista.add(pel);
            }
            ps.close();
            conn.close();
        }catch(SQLException e) {
            e.printStackTrace();
        }

        return lista;
    }

    public boolean guardar(Pelicula pel) {
        String sql = "INSERT INTO pelicula (id, titulo, director, estreno, lanzamiento, duracion, genero, idioma, descripcion, recaudacion, carnet, stock) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (
            Connection conn = connFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, pel.id);
            ps.setString(2, pel.getTitulo());
            ps.setString(3, pel.director);
            ps.setInt(4, pel.estreno);
            ps.setInt(5, pel.duracion);
            ps.setString(6, pel.genero);
            ps.setString(7, pel.idioma);
            ps.setString(8, pel.descripcion);
            ps.setDouble(9, pel.recaudacion);
            ps.setString(10, pel.carnet);
            ps.setInt(11, pel.stock);
         

            ps.executeQuery();
           
           ps.close();
           
           
            return true;
           
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }

     
}
