/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Vista;
import java.awt.GridLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import Modelo.Usuario;
/**
 *
 * @author Pacos
 */
public class Vista extends JFrame {
    private JTextField txtNombre;
    private JTextField txtApellido;
    private JTextField txtEmail;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnRegistrar;
    private JComboBox<Usuario> comboUsuarios;
    
    public Vista() {
        setTitle("Registro de Usuarios");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        JPanel panel = new JPanel(new GridLayout(0, 2, 5, 5));
        
        // Campos de registro
        panel.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panel.add(txtNombre);
        
        panel.add(new JLabel("Apellido:"));
        txtApellido = new JTextField();
        panel.add(txtApellido);
        
        panel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panel.add(txtEmail);
        
        panel.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panel.add(txtUsername);
        
        panel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);
        
        btnRegistrar = new JButton("Registrar Usuario");
        panel.add(btnRegistrar);
        
        // ComboBox para mostrar usuarios registrados
        panel.add(new JLabel("Usuarios registrados:"));
        comboUsuarios = new JComboBox<>();
        panel.add(comboUsuarios);
        
        add(panel);
    }
    
    public String getNombre() {
        return txtNombre.getText().trim();
    }
    
    public String getApellido() {
        return txtApellido.getText().trim();
    }
    
    public String getEmail() {
        return txtEmail.getText().trim();
    }
    
    public String getUsername() {
        return txtUsername.getText().trim();
    }
    
    public char[] getPassword() {
        return txtPassword.getPassword();
    }
    
    public void setUsuarios(Usuario[] usuarios) {
        comboUsuarios.removeAllItems();
        for (Usuario usuario : usuarios) {
            comboUsuarios.addItem(usuario);
        }
    }
    
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }
    
    public void limpiarCampos() {
        txtNombre.setText("");
        txtApellido.setText("");
        txtEmail.setText("");
        txtUsername.setText("");
        txtPassword.setText("");
    }
    
    public void agregarRegistrarListener(java.awt.event.ActionListener listener) {
        btnRegistrar.addActionListener(listener);
    }
}
