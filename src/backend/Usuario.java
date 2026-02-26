
package backend;
import java.sql.*;

public class Usuario  extends Persona implements gestionable{
    private String tipoUsuario;

    public Usuario(String nombre, String documento, String telefono, String correo, String tipoUsuario) {
        super(nombre, documento, telefono, correo);//hereda atributos de persona 
        this.tipoUsuario = tipoUsuario;
    }
    public String getTipoUsuario() { return tipoUsuario; }
    public void setTipoUsuario(String tipoUsuario) { this.tipoUsuario = tipoUsuario; }

   
    @Override
    public void registrar() throws SQLException {
        //aca sobre escribe  los metodos de la clase interface que se gestiona el llenado de las tablas de la base de datos 
        Connection con = ConexionBD.conectar();
        String sql = "INSERT INTO usuarios (nombre, documento, tipo_usuario, telefono, correo) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, getNombre());
        ps.setString(2, getDocumento());
        ps.setString(3, getTipoUsuario());
        ps.setString(4, getTelefono());
        ps.setString(5, getCorreo());
        ps.executeUpdate();
        System.out.println("? Usuario registrado correctamente.");
        con.close();
    }

    @Override
    public void consultar() throws SQLException {
        //igual en consultar
        Connection con = ConexionBD.conectar();
        String sql = "SELECT * FROM usuarios";
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery(sql);
        System.out.println("?LISTA DE USUARIOS:");
        while (rs.next()) {
            System.out.println(rs.getInt("id_usuario") + " - " + rs.getString("nombre") +
                               " - " + rs.getString("tipo_usuario"));
        }
        con.close();
    }

    @Override
    public void actualizar() throws SQLException {
        //igual actualizar
        Connection con = ConexionBD.conectar();
        String sql = "UPDATE usuarios SET nombre=?, tipo_usuario=?, telefono=?, correo=? WHERE documento=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, getNombre());
        ps.setString(2, getTipoUsuario());
        ps.setString(3, getTelefono());
        ps.setString(4, getCorreo());
        ps.setString(5, getDocumento());
        ps.executeUpdate();
        System.out.println("✏️ Usuario actualizado correctamente.");
        con.close();
    }

    @Override
    public void eliminar() throws SQLException {
        //igual eliminiaer 
        Connection con = ConexionBD.conectar();
        String sql = "DELETE FROM usuarios WHERE documento=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, getDocumento());
        ps.executeUpdate();
        System.out.println("🗑️ Usuario eliminado correctamente.");
        con.close();
    }
}
