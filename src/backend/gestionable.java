/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package backend;
import java.sql.SQLException;

/**
 *
 * @author Cristian
 */
public interface gestionable {
     void registrar() throws SQLException;
    void consultar() throws SQLException;
    void actualizar() throws SQLException;
    void eliminar() throws SQLException;
}
