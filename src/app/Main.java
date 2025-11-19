/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package app;

import vista.pantallas.inicio.VtnInicio;

import javax.swing.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

    // Pool para tareas paralelas (puedes usarlo en servicios)
    public static final ExecutorService EXECUTOR = Executors.newFixedThreadPool(4);

    public static void main(String[] args) {

        // Activa el estilo moderno de Swing
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        // Lanzamos la app en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> {

            System.out.println("Iniciando aplicación...");

            // Aquí arrancas tu primera pantalla
            new VtnInicio().setVisible(true);

        });
    }
}
