
package backend;
import java.sql.Date;

public class Prestamo {
    private int id_prestamo;
    private int id_usuario;
    private int id_libro;
    private Date fecha_prestamo;
    private Date fecha_devolucion;
    private String estado_prestamo;

    public Prestamo() {}

    public Prestamo(int id_prestamo, int id_usuario, int id_libro, Date fecha_prestamo, Date fecha_devolucion, String estado_prestamo) {
        this.id_prestamo = id_prestamo;
        this.id_usuario = id_usuario;
        this.id_libro = id_libro;
        this.fecha_prestamo = fecha_prestamo;
        this.fecha_devolucion = fecha_devolucion;
        this.estado_prestamo = estado_prestamo;
    }

    public int getId_prestamo() { return id_prestamo; }
    public void setId_prestamo(int id_prestamo) { this.id_prestamo = id_prestamo; }

    public int getId_usuario() { return id_usuario; }
    public void setId_usuario(int id_usuario) { this.id_usuario = id_usuario; }

    public int getId_libro() { return id_libro; }
    public void setId_libro(int id_libro) { this.id_libro = id_libro; }

    public Date getFecha_prestamo() { return fecha_prestamo; }
    public void setFecha_prestamo(Date fecha_prestamo) { this.fecha_prestamo = fecha_prestamo; }

    public Date getFecha_devolucion() { return fecha_devolucion; }
    public void setFecha_devolucion(Date fecha_devolucion) { this.fecha_devolucion = fecha_devolucion; }

    public String getEstado_prestamo() { return estado_prestamo; }
    public void setEstado_prestamo(String estado_prestamo) { this.estado_prestamo = estado_prestamo; }
}
