/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;
import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;
/**
 *
 * @author Cristian
 */
public class LibroDAO implements crud<Libro> {
    private Connection con;
    private PreparedStatement ps;
    private ResultSet rs;
    private ConexionBD cn = new ConexionBD();

    @Override
    public boolean agregar(Libro libro) {
        String sql = "INSERT INTO libros (codigo, titulo, autor, categoria, editorial, año_publicacion, estado) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            con = cn.conectar();
            ps = con.prepareStatement(sql);
            ps.setString(1, libro.getCodigo());
            ps.setString(2, libro.getTitulo());
            ps.setString(3, libro.getAutor());
            ps.setString(4, libro.getCategoria());
            ps.setString(5, libro.getEditorial());
            ps.setInt(6, libro.getAño_publicacion());
            ps.setString(7, libro.getEstado());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al agregar libro: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean actualizar(Libro libro) {
        String sql = "UPDATE libros SET codigo=?, titulo=?, autor=?, categoria=?, editorial=?, año_publicacion=?, estado=? WHERE id_libro=?";
        try {
            con = cn.conectar();
            ps = con.prepareStatement(sql);
            ps.setString(1, libro.getCodigo());
            ps.setString(2, libro.getTitulo());
            ps.setString(3, libro.getAutor());
            ps.setString(4, libro.getCategoria());
            ps.setString(5, libro.getEditorial());
            ps.setInt(6, libro.getAño_publicacion());
            ps.setString(7, libro.getEstado());
            ps.setInt(8, libro.getId_libro());
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al actualizar libro: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean eliminar(int id) {
        String sql = "DELETE FROM libros WHERE id_libro=?";
        try {
            con = cn.conectar();
            ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al eliminar libro: " + e.getMessage());
            return false;
        }
    }

    @Override
    public List<Libro> listar() {
        List<Libro> lista = new ArrayList<>();
        String sql = "SELECT * FROM libros";
        try {
            con = cn.conectar();
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();
            while (rs.next()) {
                Libro l = new Libro();
                l.setId_libro(rs.getInt("id_libro"));
                l.setCodigo(rs.getString("codigo"));
                l.setTitulo(rs.getString("titulo"));
                l.setAutor(rs.getString("autor"));
                l.setCategoria(rs.getString("categoria"));
                l.setEditorial(rs.getString("editorial"));
                l.setAño_publicacion(rs.getInt("año_publicacion"));
                l.setEstado(rs.getString("estado"));
                lista.add(l);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Error al listar libros: " + e.getMessage());
        }
        return lista;
    }
    
}
