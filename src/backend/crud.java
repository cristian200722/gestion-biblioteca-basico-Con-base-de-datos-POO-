/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package backend;

import java.util.List;
public interface crud <T> {
     public boolean agregar(T t);
    public boolean actualizar(T t);
    public boolean eliminar(int id);
    public List<T> listar();
    
}
