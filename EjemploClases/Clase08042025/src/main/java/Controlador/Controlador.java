/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;
import Modelo.GestorUsuarios;
import Modelo.Usuario;
import Vista.Vista;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 *
 * @author Pacos
 */
public class Controlador implements ActionListener {
    private GestorUsuarios gestorUsuarios;
    private Vista vista;
    
    public Controlador(GestorUsuarios gestorUsuarios, Vista vista) {
        this.gestorUsuarios = gestorUsuarios;
        this.vista = vista;
        
        // Configurar listener
        vista.agregarRegistrarListener(this);
        
        // Actualizar vista con usuarios existentes
        actualizarListaUsuarios();
    }
    
    private void actualizarListaUsuarios() {
        Usuario[] usuarios = gestorUsuarios.getUsuarios().toArray(new Usuario[0]);
        vista.setUsuarios(usuarios);
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {
        registrarUsuario();
    }
    
    private void registrarUsuario() {
        String nombre = vista.getNombre();
        String apellido = vista.getApellido();
        String email = vista.getEmail();
        String username = vista.getUsername();
        char[] password = vista.getPassword();
        
        // Validaciones básicas
        if (nombre.isEmpty() || apellido.isEmpty() || email.isEmpty() || username.isEmpty() || password.length == 0) {
            vista.mostrarMensaje("Todos los campos son obligatorios");
            return;
        }
        
        if (gestorUsuarios.existeUsername(username)) {
            vista.mostrarMensaje("El nombre de usuario ya está en uso");
            return;
        }
        
        // Crear y registrar el nuevo usuario
        Usuario nuevoUsuario = new Usuario(nombre, apellido, email, username);
        gestorUsuarios.registrarUsuario(nuevoUsuario);
        
        // Actualizar la vista y limpiar campos
        actualizarListaUsuarios();
        vista.limpiarCampos();
        vista.mostrarMensaje("Usuario registrado exitosamente");
    }
}
