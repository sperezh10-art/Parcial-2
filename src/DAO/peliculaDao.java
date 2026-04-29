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
                    pel.setTitulo(1, rs.getString("titulo"));
                    pel.setDirector(2, rs.getString("director"));
                    pel.setEstreno(3, rs.getInt("estreno"));
                    pel.setDuracion(4, rs.getInt("duracion"));
                    pel.setGenero(5, rs.getInt("genero"));
                    pel.setIdioma(6, rs.getInt("idioma"));
                    pel.setDescripcion(7, rs.getInt("descripcion"));
                    pel.setRecaudacion(8, rs.getDouble("recaudacion"));
                    pel.setCarnet(9, rs.getInt("carnet"));
                    pel.setStock(10, rs.getInt("stock"));
                    pel.setId(11, rs.getInt("id"));
                    
                    
                 
                    
                    
                    
                    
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

    public boolean actualizar(Pelicula pel) {
        String sql = "UPDATE INTO pelicula (titulo=?, director=?, estreno=?, lanzamiento=?, duracion=?, genero=?, idioma=?, descripcion=?, recaudacion=?, carnet=?, stock=? WHERE id=?)";

        try (
            Connection conn = connFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery();) {
            
            ps.setTitulo(1, rs.getString("titulo"));
            ps.setDirector(2, rs.getString("director"));
            ps.setEstreno(3, rs.getInt("estreno"));
            ps.setDuracion(4, rs.getInt("duracion"));
            ps.setGenero(5, rs.getInt("genero"));
            ps.setIdioma(6, rs.getInt("idioma"));
            ps.setDescripcion(7, rs.getInt("descripcion"));
            ps.setRecaudacion(8, rs.getDouble("recaudacion"));
            ps.setCarnet(9, rs.getInt("carnet"));
            ps.setStock(10, rs.getInt("stock"));
            ps.setId(11, rs.getInt("id"));
         
            

            ps.executeUpdate();
           
           ps.close();
           
           
            return true;
           
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return false;
    }
    
    public Pelicula eliminar(int id){
        String sql = "DELETE from pelicula WHERE id=?";
        
        try (
            Connection conn = connFactory.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql); ) {
            
            ps.getId(int id);
            ps.executeUpdate();
            
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
     
}
