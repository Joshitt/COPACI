/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.copaci;

import dao.CiudadanoDAO;
import dao.ExpedienteDAO;
import modelos.Ciudadano;
import modelos.Expediente;
import vista.temas.Colores;
import vista.temas.Estilos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class VtnListaExpedientes extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;

    private JTextField txtBuscar;
    private JButton btnBuscar, btnEditar, btnNuevo, btnEliminar, btnVolver;

    private final ExpedienteDAO expedienteDAO = new ExpedienteDAO();
    private final CiudadanoDAO ciudadanoDAO = new CiudadanoDAO();

    public VtnListaExpedientes() {
        initUI();
        cargarTabla();
        setupListeners();
    }

    private void initUI() {
        setTitle("Expedientes COPACI");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Colores.BACKGROUND);

        // ============================================================
        // HEADER
        // ============================================================
        JPanel header = new JPanel();
        header.setBackground(Colores.PRIMARY);
        header.setPreferredSize(new Dimension(900, 70));

        JLabel lblTitulo = new JLabel("Listado de Expedientes", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);
        header.add(lblTitulo);

        // ============================================================
        // BUSCADOR
        // ============================================================
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.setBackground(Colores.BACKGROUND);

        txtBuscar = new JTextField(25);
        btnBuscar = Estilos.primaryButton("Buscar");
        btnNuevo = Estilos.primaryButton("Nuevo");

        panelBusqueda.add(new JLabel("Nombre ciudadano:"));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnNuevo);

        // ============================================================
        // TABLA
        // ============================================================
        modelo = new DefaultTableModel(
                new String[]{
                        "ID Expediente", "Ciudadano", "Periodo Inicio", "Periodo Fin"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(26);

        JScrollPane scroll = new JScrollPane(tabla);

        // ============================================================
        // BOTONES
        // ============================================================
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(Colores.BACKGROUND);

        btnEditar = Estilos.primaryButton("Editar");
        btnEliminar = Estilos.primaryButton("Eliminar");
        btnVolver = Estilos.primaryButton("Volver");
        btnVolver.setBackground(Color.GRAY);

        panelBotones.add(btnEditar);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVolver);

        // ============================================================
        // ENSAMBLAR
        // ============================================================
        main.add(header, BorderLayout.NORTH);
        main.add(panelBusqueda, BorderLayout.BEFORE_FIRST_LINE);
        main.add(scroll, BorderLayout.CENTER);
        main.add(panelBotones, BorderLayout.SOUTH);

        add(main);
    }

    // ====================================================================
    // CARGA DE TABLA
    // ====================================================================
    private void cargarTabla() {
        modelo.setRowCount(0);

        try {
            List<Expediente> lista = expedienteDAO.listarTodos();

            for (Expediente e : lista) {

                Ciudadano c = ciudadanoDAO.buscarPorId(e.getIdCiudadano());
                String nombre = c != null ? c.getNombre() + " " + c.getApellidos() : "(Desconocido)";

                modelo.addRow(new Object[]{
                        e.getIdExpediente(),
                        nombre,
                        e.getPeriodoInicio(),
                        e.getPeriodoFin()
                });
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error cargando expedientes: " + ex.getMessage());
        }
    }

    // ====================================================================
    // EVENTOS
    // ====================================================================
    private void setupListeners() {

        // Buscar por nombre
        btnBuscar.addActionListener(e -> buscar());

        // Formulario de expediente nuevo
        btnNuevo.addActionListener(e -> crearNuevoExpediente());

        // Editar expediente
        btnEditar.addActionListener(e -> editar());

        // Eliminar expediente
        btnEliminar.addActionListener(e -> eliminar());

        // Volver
        btnVolver.addActionListener(e -> {
            new VtnDashboardCopaci().setVisible(true);
            dispose();
        });
    }

    private void buscar() {
        try {
            String texto = txtBuscar.getText().trim();

            if (texto.isEmpty()) {
                cargarTabla();
                return;
            }

            modelo.setRowCount(0);

            // Buscar ciudadanos cuyo nombre coincida
            List<Ciudadano> ciudadanos = ciudadanoDAO.buscarNombre(texto);

            for (Ciudadano c : ciudadanos) {

                Expediente e = expedienteDAO.buscarPorCiudadano(c.getIdCiudadano());
                if (e != null) {
                    modelo.addRow(new Object[]{
                            e.getIdExpediente(),
                            c.getNombre() + " " + c.getApellidos(),
                            e.getPeriodoInicio(),
                            e.getPeriodoFin()
                    });
                }
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error en la búsqueda: " + ex.getMessage());
        }
    }

    private void crearNuevoExpediente() {

        String textoBusqueda = txtBuscar.getText().trim();

        if (textoBusqueda.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Primero escribe el nombre del ciudadano para crear su expediente.");
            return;
        }

        try {
            List<Ciudadano> lista = ciudadanoDAO.buscarNombre(textoBusqueda);

            if (lista.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No se encontró ningún ciudadano.");
                return;
            }

            // si hay más de uno, seleccionar
            Ciudadano c;

            if (lista.size() == 1) {
                c = lista.get(0);
            } else {
                Object seleccionado = JOptionPane.showInputDialog(
                        this,
                        "Selecciona ciudadano:",
                        "Coincidencias",
                        JOptionPane.QUESTION_MESSAGE,
                        null,
                        lista.stream().map(ci -> ci.getNombre() + " " + ci.getApellidos()).toArray(),
                        null
                );

                if (seleccionado == null) return;

                String nombreSel = seleccionado.toString();
                c = lista.stream().filter(ci -> (ci.getNombre() + " " + ci.getApellidos()).equals(nombreSel)).findFirst().get();
            }

            new FormExpediente(c).setVisible(true);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error creando expediente: " + ex.getMessage());
        }
    }

    private void editar() {
        int row = tabla.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un expediente.");
            return;
        }

        int idExpediente = (Integer) modelo.getValueAt(row, 0);

        try {
            Expediente e = expedienteDAO.buscarPorId(idExpediente);
            Ciudadano c = ciudadanoDAO.buscarPorId(e.getIdCiudadano());

            new FormExpediente(c).setVisible(true);
            dispose();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error abriendo expediente: " + ex.getMessage());
        }
    }

    private void eliminar() {
        int row = tabla.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un expediente.");
            return;
        }

        int idExpediente = (Integer) modelo.getValueAt(row, 0);

        int resp = JOptionPane.showConfirmDialog(
                this,
                "¿Eliminar expediente permanentemente?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (resp == JOptionPane.YES_OPTION) {
            try {
                expedienteDAO.eliminar(idExpediente);
                cargarTabla();
                JOptionPane.showMessageDialog(this, "Expediente eliminado.");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error eliminando: " + ex.getMessage());
            }
        }
    }
}

