/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import vista.Vista;
import modelo.Tarea;

/**
 *
 * @author Alumno
 */
public class Controlador {
    private Vista vista;
    private ArrayList<Tarea> tareas;
    private DefaultListModel<Tarea> modeloTareas;
    private DefaultListModel<Tarea> modeloCompletadas;

    public Controlador(Vista vista) {
        this.vista = vista;
        this.tareas = new ArrayList<>();
        this.modeloTareas = new DefaultListModel<>();
        this.modeloCompletadas = new DefaultListModel<>();

        this.vista.getLstTareas().setModel(modeloTareas);
        this.vista.getLstCompletadas().setModel(modeloCompletadas);

        agregarListeners();
    }

    private void agregarListeners() {
        // Botón Agregar
        vista.getBtnAgregarTarea().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombre = vista.getTxtTareaNueva().getText().trim();
                if (!nombre.isEmpty()) {
                    Tarea tarea = new Tarea(nombre);
                    tareas.add(tarea);
                    modeloTareas.addElement(tarea);
                    vista.getTxtTareaNueva().setText(""); // limpiar campo
                }
            }
        });

        // Botón Marcar como completada
        vista.getBtnMarcarTarea().addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                Tarea tareaSeleccionada = vista.getLstTareas().getSelectedValue();
                if (tareaSeleccionada != null && !tareaSeleccionada.isCompletada()) {
                    tareaSeleccionada.marcarComoCompletada();
                    modeloTareas.removeElement(tareaSeleccionada);
                    modeloCompletadas.addElement(tareaSeleccionada);
                }
            }
        });
    }
}
