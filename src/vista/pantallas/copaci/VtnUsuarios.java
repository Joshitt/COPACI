/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.copaci;

import vista.temas.Colores;
import vista.temas.Estilos;

import javax.swing.*;
import java.awt.*;

public class VtnUsuarios extends JFrame {

    public VtnUsuarios() {
        initUI();
    }

    private void initUI() {

        setTitle("Administrar Usuarios");
        setSize(650, 480);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Colores.BACKGROUND);

        JLabel lblTitulo = new JLabel("Administración de Usuarios", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(Colores.PRIMARY);
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        JLabel lblInfo = new JLabel(
                "Aquí puedes registrar, editar y eliminar usuarios del sistema.",
                SwingConstants.CENTER);
        lblInfo.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        lblInfo.setForeground(Colores.TEXT_SECONDARY);

        JButton btnVolver = Estilos.primaryButton("Volver");
        btnVolver.addActionListener(e -> dispose());

        JPanel panelBoton = new JPanel();
        panelBoton.setBackground(Colores.BACKGROUND);
        panelBoton.add(btnVolver);

        panel.add(lblTitulo, BorderLayout.NORTH);
        panel.add(lblInfo, BorderLayout.CENTER);
        panel.add(panelBoton, BorderLayout.SOUTH);

        add(panel);
    }
}

