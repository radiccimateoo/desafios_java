/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package desafio7;

import controlador.Controlador;
import vista.Vista;
import modelo.Tarea;

/**
 *
 * @author Alumno
 */
public class Desafio7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                Vista v = new Vista();
                Controlador c = new Controlador(v);
                v.setVisible(true);
            }
        });
    }
    
}
