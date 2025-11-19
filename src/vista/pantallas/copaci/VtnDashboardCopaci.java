/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.copaci;

import seguridad.SessionManager;
import vista.pantallas.inicio.VtnInicio;
import vista.temas.Colores;
import vista.temas.Estilos;

import javax.swing.*;
import java.awt.*;

public class VtnDashboardCopaci extends JFrame
{

    private JLabel lblUsuario;
    private JPanel panelCards;

    public VtnDashboardCopaci()
    {
        initUI();
        cargarUsuario();
        setupActions();
    }

    private void initUI()
    {
        setTitle("Módulo COPACI - Dashboard");
        setSize(900, 620);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setResizable(false);

        // PANEL PRINCIPAL
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Colores.BACKGROUND);

        // ===========================================================
        // HEADER
        // ===========================================================
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Colores.PRIMARY);
        header.setPreferredSize(new Dimension(900, 80));

        JLabel title = new JLabel("COPACI - Panel de Control", JLabel.LEFT);
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setBorder(BorderFactory.createEmptyBorder(0, 20, 0, 0));

        lblUsuario = new JLabel("Usuario", JLabel.RIGHT);
        lblUsuario.setForeground(Color.WHITE);
        lblUsuario.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblUsuario.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));

        header.add(title, BorderLayout.WEST);
        header.add(lblUsuario, BorderLayout.EAST);

        // ===========================================================
        // CONTENIDO (TARJETAS)
        // ===========================================================
        panelCards = new JPanel();
        panelCards.setLayout(new GridLayout(2, 3, 20, 20));
        panelCards.setBackground(Colores.BACKGROUND);
        panelCards.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // TARJETAS
        panelCards.add(crearCard("Habitantes", "Gestionar habitantes", () -> abrirHabitantes()));
        panelCards.add(crearCard("Expedientes", "Control de expedientes", () -> abrirExpedientes()));
        panelCards.add(crearCard("Pagos", "Registro de pagos", () -> abrirPagos()));

        panelCards.add(crearCard("Tarifas", "Configurar tarifas", () -> abrirTarifas()));
        panelCards.add(crearCard("Reportes", "Generar reportes", () -> abrirReportes()));
        panelCards.add(crearCard("Usuarios", "Administrar usuarios", () -> abrirUsuarios()));

        // ===========================================================
        // BOTÓN DE REGRESO
        // ===========================================================
        JButton btnVolver = Estilos.primaryButton("Volver");
        btnVolver.setBackground(Color.GRAY);
        btnVolver.setPreferredSize(new Dimension(140, 40));
        btnVolver.addActionListener(e ->
        {
            new VtnInicio().setVisible(true);
            dispose();
        });

        JPanel panelInferior = new JPanel();
        panelInferior.setBackground(Colores.BACKGROUND);
        panelInferior.add(btnVolver);

        // JUNTAR TODO
        panel.add(header, BorderLayout.NORTH);
        panel.add(panelCards, BorderLayout.CENTER);
        panel.add(panelInferior, BorderLayout.SOUTH);

        add(panel);
    }

    private void cargarUsuario()
    {
        if (SessionManager.getUsuarioActual() != null)
        {
            lblUsuario.setText(
                    "Usuario: " + SessionManager.getUsuarioActual()
                    + "  |  Rol: " + SessionManager.getRol()
            );
        }
    }

    // ===========================================================
    // CARDS
    // ===========================================================
    private JPanel crearCard(String titulo, String descripcion, Runnable action)
    {

        JPanel card = new JPanel();
        card.setLayout(new BorderLayout());
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
        card.setCursor(new Cursor(Cursor.HAND_CURSOR));

        JLabel lblTitulo = new JLabel(titulo, JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 20));
        lblTitulo.setForeground(Colores.TEXT_PRIMARY);

        JLabel lblDesc = new JLabel(descripcion, JLabel.CENTER);
        lblDesc.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        lblDesc.setForeground(Colores.TEXT_SECONDARY);

        JPanel panelText = new JPanel(new GridLayout(2, 1));
        panelText.setBackground(Color.WHITE);
        panelText.add(lblTitulo);
        panelText.add(lblDesc);

        // Evento de click
        card.addMouseListener(new java.awt.event.MouseAdapter()
        {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e)
            {
                action.run();
            }
        });

        card.add(panelText, BorderLayout.CENTER);

        return card;
    }

    // ===========================================================
    // ACCIONES (navegación)
    // ===========================================================
    private void setupActions()
    {
    }

    private void abrirHabitantes()
    {
        new VtnListaCiudadanos().setVisible(true);
        dispose();
    }

    private void abrirExpedientes()
    {
        new VtnListaExpedientes().setVisible(true);
        dispose();
    }

    private void abrirPagos()
    {
        new VtnListaPagos().setVisible(true);
        dispose();
    }

    private void abrirTarifas()
    {
        new VtnTarifas().setVisible(true);
        dispose();
    }

    private void abrirReportes()
    {
        new VtnReportes().setVisible(true);
        dispose();
    }

    private void abrirUsuarios()
    {
        new VtnUsuarios().setVisible(true);
        dispose();
    }

}
