/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.inicio;

import seguridad.SessionManager;
//import vista.pantallas.seleccion.VtnSeleccionar;
import vista.pantallas.login.LoginView;
import vista.temas.Colores;
import vista.temas.Estilos;

import javax.swing.*;
import java.awt.*;
import vista.pantallas.seleccion.VtnSeleccionar;

public class VtnInicio extends JFrame {

    private JLabel lblBienvenida;
    private JButton btnSeleccionarModulo;
    private JButton btnCerrarSesion;

    public VtnInicio() {
        initUI();
        cargarDatosUsuario();
        setupListeners();
    }

    private void initUI() {
        setTitle("Panel Principal - Sistema COPACI");
        setSize(600, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // Panel general
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Colores.BACKGROUND);

        // ─────────────────────────────────────────────────────────────
        // PANEL SUPERIOR
        // ─────────────────────────────────────────────────────────────
        JPanel header = new JPanel();
        header.setBackground(Colores.PRIMARY);
        header.setPreferredSize(new Dimension(600, 90));
        header.setLayout(new BorderLayout());

        JLabel titulo = new JLabel("SISTEMA DE CONTROL COMUNAL", JLabel.CENTER);
        titulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        titulo.setForeground(Color.WHITE);

        header.add(titulo, BorderLayout.CENTER);

        // ─────────────────────────────────────────────────────────────
        // PANEL CENTRAL (CONTENIDO)
        // ─────────────────────────────────────────────────────────────
        JPanel contenido = new JPanel();
        contenido.setBackground(Colores.BACKGROUND);
        contenido.setLayout(new BoxLayout(contenido, BoxLayout.Y_AXIS));
        contenido.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Mensaje de usuario
        lblBienvenida = new JLabel("Bienvenido", JLabel.CENTER);
        lblBienvenida.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblBienvenida.setForeground(Colores.TEXT_PRIMARY);
        lblBienvenida.setAlignmentX(Component.CENTER_ALIGNMENT);

        contenido.add(lblBienvenida);
        contenido.add(Box.createVerticalStrut(30));

        // Botón Seleccionar Modulo
        btnSeleccionarModulo = Estilos.primaryButton("Seleccionar módulo");
        btnSeleccionarModulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        contenido.add(btnSeleccionarModulo);
        contenido.add(Box.createVerticalStrut(25));

        // Botón Cerrar Sesión
        btnCerrarSesion = Estilos.primaryButton("Cerrar sesión");
        btnCerrarSesion.setBackground(Color.GRAY);
        btnCerrarSesion.setAlignmentX(Component.CENTER_ALIGNMENT);
        contenido.add(btnCerrarSesion);

        // ─────────────────────────────────────────────────────────────
        // Unir paneles
        // ─────────────────────────────────────────────────────────────
        panel.add(header, BorderLayout.NORTH);
        panel.add(contenido, BorderLayout.CENTER);

        add(panel);
    }

    private void cargarDatosUsuario() {
        if (SessionManager.getUsuarioActual() != null) {
            lblBienvenida.setText(
                    "Bienvenido, " +
                    SessionManager.getUsuarioActual()+
                    " (" + SessionManager.getRol() + ")"
            );
        }
    }

    private void setupListeners() {

        // Ir a seleccionar COPACI/CAP
        btnSeleccionarModulo.addActionListener(e -> {
            new VtnSeleccionar().setVisible(true);
            dispose();
        });

        // Cerrar sesión
        btnCerrarSesion.addActionListener(e -> {
            SessionManager.cerrarSesion();
            new LoginView().setVisible(true);
            dispose();
        });
    }
}

