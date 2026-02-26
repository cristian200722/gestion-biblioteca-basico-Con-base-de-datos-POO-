/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Cristian
 */
public class prestamoDao {
    public boolean agregar(Prestamo p) {
        String sql = "INSERT INTO prestamos (id_usuario, id_libro, fecha_prestamo, fecha_devolucion, estado_prestamo) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getId_usuario());
            ps.setInt(2, p.getId_libro());
            ps.setDate(3, p.getFecha_prestamo());
            ps.setDate(4, p.getFecha_devolucion());
            ps.setString(5, p.getEstado_prestamo());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error al agregar préstamo: " + e);
            return false;
        }
    }

    public boolean actualizar(Prestamo p) {
        String sql = "UPDATE prestamos SET id_usuario=?, id_libro=?, fecha_prestamo=?, fecha_devolucion=?, estado_prestamo=? WHERE id_prestamo=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getId_usuario());
            ps.setInt(2, p.getId_libro());
            ps.setDate(3, p.getFecha_prestamo());
            ps.setDate(4, p.getFecha_devolucion());
            ps.setString(5, p.getEstado_prestamo());
            ps.setInt(6, p.getId_prestamo());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error al actualizar préstamo: " + e);
            return false;
        }
    }

    public boolean eliminar(int id) {
        String sql = "DELETE FROM prestamos WHERE id_prestamo=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Error al eliminar préstamo: " + e);
            return false;
        }
    }

    public List<Prestamo> listar() {
        List<Prestamo> lista = new ArrayList<>();
        String sql = "SELECT * FROM prestamos";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Prestamo p = new Prestamo();
                p.setId_prestamo(rs.getInt("id_prestamo"));
                p.setId_usuario(rs.getInt("id_usuario"));
                p.setId_libro(rs.getInt("id_libro"));
                p.setFecha_prestamo(rs.getDate("fecha_prestamo"));
                p.setFecha_devolucion(rs.getDate("fecha_devolucion"));
                p.setEstado_prestamo(rs.getString("estado_prestamo"));
                lista.add(p);
            }
        } catch (Exception e) {
            System.out.println("Error al listar préstamos: " + e);
        }
        return lista;
    }
}
