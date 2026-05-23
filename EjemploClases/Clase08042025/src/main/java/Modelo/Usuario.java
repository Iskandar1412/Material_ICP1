/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;
import java.io.Serializable;
/**
 *
 * @author Pacos
 */
public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private String apellido;
    private String email;
    private String username;
    
    public Usuario(String nombre, String apellido, String email, String username) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.username = username;
    }
    
    public String getNombreCompleto() {
        return nombre + " " + apellido;
    }
    
    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    
    public String getApellido() {
        return apellido;
    }
    
    public String getEmail() {
        return email;
    }
    
    public String getUsername() {
        return username;
    }
    
    @Override
    public String toString() {
        return username + " - " + getNombreCompleto();
    }
}
