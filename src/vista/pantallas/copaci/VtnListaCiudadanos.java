/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.copaci;


import dao.CiudadanoDAO;
import modelos.Ciudadano;
import vista.temas.Colores;
import vista.temas.Estilos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class VtnListaCiudadanos extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;

    private JTextField txtBuscar;
    private JButton btnBuscar, btnEditar, btnFallecido, btnEliminar, btnVolver, btnAgregar;

    private final CiudadanoDAO ciudadanoDAO = new CiudadanoDAO();

    public VtnListaCiudadanos() {
        initUI();
        cargarTabla();
        setupListeners();
    }

    private void initUI() {
        setTitle("Listado de Habitantes");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Colores.BACKGROUND);

        // =========================================================
        // HEADER
        // =========================================================
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Colores.PRIMARY);
        header.setPreferredSize(new Dimension(900, 70));

        JLabel lblTitulo = new JLabel("Listado de Habitantes", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);
        header.add(lblTitulo, BorderLayout.CENTER);

        // =========================================================
        // PANEL SUPERIOR (BUSCADOR)
        // =========================================================
        JPanel panelBusqueda = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelBusqueda.setBackground(Colores.BACKGROUND);
        panelBusqueda.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        txtBuscar = new JTextField(25);
        btnBuscar = Estilos.primaryButton("Buscar");
        btnAgregar = Estilos.primaryButton("Nuevo");

        panelBusqueda.add(new JLabel("Buscar:"));
        panelBusqueda.add(txtBuscar);
        panelBusqueda.add(btnBuscar);
        panelBusqueda.add(btnAgregar);

        // =========================================================
        // TABLA
        // =========================================================
        modelo = new DefaultTableModel(
                new String[]{
                        "ID", "Nombre", "Apellidos", "Teléfono", "Domicilio", "Categoría", "Estado"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // tabla solo lectura
            }
        };

        tabla = new JTable(modelo);
        tabla.setRowHeight(25);
        tabla.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));

        JScrollPane scroll = new JScrollPane(tabla);

        // =========================================================
        // BOTONES CRUD
        // =========================================================
        JPanel panelBotones = new JPanel();
        panelBotones.setBackground(Colores.BACKGROUND);

        btnEditar = Estilos.primaryButton("Editar");
        btnFallecido = Estilos.primaryButton("Marcar Fallecido");
        btnEliminar = Estilos.primaryButton("Eliminar");
        btnVolver = Estilos.primaryButton("Volver");
        btnVolver.setBackground(Color.GRAY);

        panelBotones.add(btnEditar);
        panelBotones.add(btnFallecido);
        panelBotones.add(btnEliminar);
        panelBotones.add(btnVolver);

        // =========================================================
        // ARMAR VISTA
        // =========================================================
        main.add(header, BorderLayout.NORTH);
        main.add(panelBusqueda, BorderLayout.BEFORE_FIRST_LINE);
        main.add(scroll, BorderLayout.CENTER);
        main.add(panelBotones, BorderLayout.SOUTH);

        add(main);
    }

    // =====================================================================
    // CARGAR TABLA
    // =====================================================================
    private void cargarTabla() {
        modelo.setRowCount(0);

        try {
            List<Ciudadano> lista = ciudadanoDAO.listarTodos();

            for (Ciudadano c : lista) {
                modelo.addRow(new Object[]{
                        c.getIdCiudadano(),
                        c.getNombre(),
                        c.getApellidos(),
                        c.getTelefono(),
                        c.getDomicilio(),
                        c.getCategoria(),
                        c.isFallecido() ? "Fallecido" : "Activo"
                });
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error cargando lista: " + e.getMessage());
        }
    }

    // =====================================================================
    // EVENTOS
    // =====================================================================
    private void setupListeners() {

        // Buscar
        btnBuscar.addActionListener(e -> buscar());

        // Nuevo
        btnAgregar.addActionListener(e -> {
            new FormCiudadano().setVisible(true);
        });

        // Editar
        btnEditar.addActionListener(e -> editarSeleccionado());

        // Marcar fallecido
        btnFallecido.addActionListener(e -> marcarFallecido());

        // Eliminar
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
            modelo.setRowCount(0);

            List<Ciudadano> lista;

            if (texto.isEmpty()) {
                lista = ciudadanoDAO.listarTodos();
            } else {
                lista = ciudadanoDAO.buscarNombre(texto);
            }

            for (Ciudadano c : lista) {
                modelo.addRow(new Object[]{
                        c.getIdCiudadano(),
                        c.getNombre(),
                        c.getApellidos(),
                        c.getTelefono(),
                        c.getDomicilio(),
                        c.getCategoria(),
                        c.isFallecido() ? "Fallecido" : "Activo"
                });
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error en búsqueda: " + e.getMessage());
        }
    }

    private void editarSeleccionado() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un habitante.");
            return;
        }

        int id = (Integer) modelo.getValueAt(fila, 0);

        try {
            Ciudadano c = ciudadanoDAO.buscarPorId(id);
            new FormCiudadano(c).setVisible(true);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al abrir el registro: " + e.getMessage());
        }
    }

    private void marcarFallecido() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un habitante.");
            return;
        }

        int id = (Integer) modelo.getValueAt(fila, 0);

        try {
            ciudadanoDAO.marcarFallecido(id);
            JOptionPane.showMessageDialog(this, "Habitante marcado como fallecido.");
            cargarTabla();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void eliminar() {

        int fila = tabla.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un habitante.");
            return;
        }

        int id = (Integer) modelo.getValueAt(fila, 0);

        int opc = JOptionPane.showConfirmDialog(this,
                "¿Seguro de eliminar este registro?",
                "Confirmar",
                JOptionPane.YES_NO_OPTION);

        if (opc == JOptionPane.YES_OPTION) {
            try {
                // OJO: esto borra permanentemente
                // Si quieres un "eliminado lógico" puedo ajustarlo
                ciudadanoDAO.eliminar(id);
                cargarTabla();

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error eliminando: " + e.getMessage());
            }
        }
    }
}

