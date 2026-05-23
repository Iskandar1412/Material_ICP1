/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package iniciosecion.clase08042025;
import Modelo.GestorUsuarios;
import Controlador.Controlador;
import Vista.Vista;
/**
 *
 * @author Pacos
 */
public class Clase08042025 {

    public static void main(String[] args) {
        GestorUsuarios usuarios = new GestorUsuarios();
        Vista vista = new Vista();
        Controlador controlador = new Controlador(usuarios, vista);
        
        vista.setVisible(true);
        vista.setLocationRelativeTo(null);
    }
}
