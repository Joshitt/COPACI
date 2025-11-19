/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.seleccion;

import seguridad.SessionManager;
import vista.pantallas.copaci.VtnDashboardCopaci;
import vista.pantallas.cap.VtnCapModulo;
import vista.pantallas.inicio.VtnInicio;
import vista.temas.Colores;
import vista.temas.Estilos;

import javax.swing.*;
import java.awt.*;

public class VtnSeleccionar extends JFrame {

    private JLabel lblUsuario;
    private JButton btnCopaci;
    private JButton btnCap;
    private JButton btnVolver;

    public VtnSeleccionar() {
        initUI();
        cargarUsuario();
        setupListeners();
    }

    private void initUI() {
        setTitle("Seleccionar módulo - Sistema COPACI");
        setSize(600, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        // Panel principal
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Colores.BACKGROUND);

        // ---------------------------------------------------------
        // HEADER
        // ---------------------------------------------------------
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Colores.PRIMARY);
        header.setPreferredSize(new Dimension(600, 90));

        JLabel lblTitulo = new JLabel("SELECCIÓN DE MÓDULO", JLabel.CENTER);
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));

        header.add(lblTitulo, BorderLayout.CENTER);

        // ---------------------------------------------------------
        // CONTENIDO
        // ---------------------------------------------------------
        JPanel content = new JPanel();
        content.setBackground(Colores.BACKGROUND);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBorder(BorderFactory.createEmptyBorder(20, 40, 20, 40));

        lblUsuario = new JLabel("Usuario", JLabel.CENTER);
        lblUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblUsuario.setForeground(Colores.TEXT_PRIMARY);
        lblUsuario.setAlignmentX(Component.CENTER_ALIGNMENT);

        content.add(lblUsuario);
        content.add(Box.createVerticalStrut(20));

        btnCopaci = Estilos.primaryButton("MÓDULO COPACI");
        btnCopaci.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnCopaci.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnCap = Estilos.primaryButton("MÓDULO CAP");
        btnCap.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnCap.setAlignmentX(Component.CENTER_ALIGNMENT);

        btnVolver = Estilos.primaryButton("Volver");
        btnVolver.setBackground(Color.GRAY);
        btnVolver.setAlignmentX(Component.CENTER_ALIGNMENT);

        content.add(btnCopaci);
        content.add(Box.createVerticalStrut(20));
        content.add(btnCap);
        content.add(Box.createVerticalStrut(30));
        content.add(btnVolver);

        // Combinar paneles
        panel.add(header, BorderLayout.NORTH);
        panel.add(content, BorderLayout.CENTER);

        add(panel);
    }

    private void cargarUsuario() {
        if (SessionManager.getUsuarioActual() != null) {
            lblUsuario.setText(
                "Usuario: " + SessionManager.getUsuarioActual()+
                "   |   Rol: " + SessionManager.getRol()
            );
        }
    }

    private void setupListeners() {

        // Módulo COPACI
        btnCopaci.addActionListener(e -> {
            new VtnDashboardCopaci().setVisible(true);
            dispose();
        });

        // Módulo CAP
        btnCap.addActionListener(e -> {
            new VtnCapModulo().setVisible(true);
            dispose();
        });

        // Volver
        btnVolver.addActionListener(e -> {
            new VtnInicio().setVisible(true);
            dispose();
        });
    }
}
