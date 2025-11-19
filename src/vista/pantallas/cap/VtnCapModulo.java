/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.cap;

import vista.temas.Colores;
import vista.temas.Estilos;
import vista.pantallas.inicio.VtnInicio;

import javax.swing.*;
import java.awt.*;

public class VtnCapModulo extends JFrame {

    private JButton btnCiudadanos;
    private JButton btnActividades;
    private JButton btnApoyos;
    private JButton btnReportes;
    private JButton btnRegresar;

    public VtnCapModulo() {
        initUI();
    }

    // ============================================================
    // UI PRINCIPAL
    // ============================================================
    private void initUI() {
        setTitle("Módulo CAP");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Colores.BACKGROUND);

        // ---------------- TITULO ----------------
        JLabel titulo = new JLabel("MÓDULO CAP", SwingConstants.CENTER);
        titulo.setFont(Estilos.fontTitle());
        titulo.setForeground(Colores.PRIMARY_DARK);
        titulo.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));
        main.add(titulo, BorderLayout.NORTH);

        // ---------------- BOTONES MODULARES ----------------
        JPanel grid = new JPanel(new GridLayout(2, 3, 20, 20));
        grid.setBackground(Colores.BACKGROUND);
        grid.setBorder(BorderFactory.createEmptyBorder(30, 40, 40, 40));

        btnCiudadanos = Estilos.bigButton("Ciudadanos");
        btnActividades = Estilos.bigButton("Actividades");
        btnApoyos = Estilos.bigButton("Apoyos y Beneficios");
        btnReportes = Estilos.bigButton("Reportes CAP");
        btnRegresar = Estilos.bigButton("Regresar al Inicio");

        grid.add(btnCiudadanos);
        grid.add(btnActividades);
        grid.add(btnApoyos);
        grid.add(btnReportes);
        grid.add(btnRegresar);

        main.add(grid, BorderLayout.CENTER);

        add(main);

        setupListeners();
    }

    // ============================================================
    // EVENTOS
    // ============================================================
    private void setupListeners() {

        // --- Ciudadanos CAP ---
        btnCiudadanos.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Aquí abrirás el módulo de ciudadanos CAP.\n\n" +
                    "Puedes conectar esta acción a la pantalla que tú definas.",
                    "Información", JOptionPane.INFORMATION_MESSAGE);
        });

        // --- Actividades ---
        btnActividades.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "En este espacio podrás manejar actividades del CAP.",
                    "Módulo en construcción", JOptionPane.INFORMATION_MESSAGE);
        });

        // --- Apoyos ---
        btnApoyos.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Aquí se gestionarán apoyos / programas sociales del CAP.",
                    "Módulo en construcción", JOptionPane.INFORMATION_MESSAGE);
        });

        // --- Reportes ---
        btnReportes.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Generarás reportes CAP aquí.",
                    "Módulo pendiente", JOptionPane.INFORMATION_MESSAGE);
        });

        // --- Regresar ---
        btnRegresar.addActionListener(e -> {
            new VtnInicio().setVisible(true);
            this.dispose();
        });
    }
}
