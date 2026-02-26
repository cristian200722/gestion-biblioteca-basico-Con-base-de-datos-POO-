/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package backend;


public class Libro extends Recurso  {
    private int id_libro;
    private String autor;
    private String categoria;
    private String editorial;
    private int año_publicacion;
    private String estado;

    public Libro() {}

    public Libro(int id_libro, String codigo, String titulo, String autor, String categoria, String editorial, int año_publicacion, String estado) {
        super(codigo, titulo); // hereda de Recurso
        this.id_libro = id_libro;
        this.autor = autor;
        this.categoria = categoria;
        this.editorial = editorial;
        this.año_publicacion = año_publicacion;
        this.estado = estado;
    }


    public int getId_libro() { return id_libro; }
    public void setId_libro(int id_libro) { this.id_libro = id_libro; }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getEditorial() { return editorial; }
    public void setEditorial(String editorial) { this.editorial = editorial; }

    public int getAño_publicacion() { return año_publicacion; }
    public void setAño_publicacion(int anio_publicacion) { this.año_publicacion = año_publicacion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    @Override
    public String getTipoRecurso() {
        return "Libro";
    }
}