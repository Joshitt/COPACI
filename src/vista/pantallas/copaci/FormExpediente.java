/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.copaci;

import dao.CiudadanoDAO;
import dao.ExpedienteDAO;
import dao.RegistroAnualDAO;

import modelos.Ciudadano;
import modelos.Expediente;
import modelos.RegistroAnual;

import vista.temas.Colores;
import vista.temas.Estilos;


import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class FormExpediente extends JFrame {

    private JComboBox<Integer> cbPeriodoInicio, cbPeriodoFin;
    private JButton btnGuardar, btnVolver, btnCalcularDeuda;

    private JTable tablaRegistros;
    private RegistroTableModel modeloTabla;

    private Ciudadano ciudadano;
    private Expediente expediente;

    private final ExpedienteDAO expedienteDAO = new ExpedienteDAO();
    private final RegistroAnualDAO registroDAO = new RegistroAnualDAO();

    public FormExpediente(Ciudadano ciudadano) {
        this.ciudadano = ciudadano;
        initUI();
        cargarExpediente();
        setupListeners();
    }

    // ============================================================
    // INTERFAZ
    // ============================================================
    private void initUI() {

        setTitle("Expediente de " + ciudadano.getNombre());
        setSize(1000, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Colores.BACKGROUND);

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(Colores.PRIMARY);
        header.setPreferredSize(new Dimension(1000, 70));

        JLabel lblTitulo = new JLabel("EXPEDIENTE — " + ciudadano.getNombre(), JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 24));
        lblTitulo.setForeground(Color.WHITE);
        header.add(lblTitulo);

        // PERIODO
        JPanel periodoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        periodoPanel.setBackground(Colores.BACKGROUND);

        cbPeriodoInicio = new JComboBox<>();
        cbPeriodoFin = new JComboBox<>();

        int anioActual = java.time.Year.now().getValue();
        for (int a = ciudadano.getFechaNacimiento().toLocalDate().getYear(); a <= anioActual + 2; a++) {
            cbPeriodoInicio.addItem(a);
            cbPeriodoFin.addItem(a);
        }

        periodoPanel.add(new JLabel("Periodo inicio:"));
        periodoPanel.add(cbPeriodoInicio);
        periodoPanel.add(new JLabel("Periodo fin:"));
        periodoPanel.add(cbPeriodoFin);

        // Tabla de registros
        modeloTabla = new RegistroTableModel();
        tablaRegistros = new JTable(modeloTabla);
        tablaRegistros.setRowHeight(28);

        JScrollPane scroll = new JScrollPane(tablaRegistros);

        // BOTONES
        JPanel botones = new JPanel();
        botones.setBackground(Colores.BACKGROUND);

        btnGuardar = Estilos.primaryButton("Guardar");
        btnCalcularDeuda = Estilos.primaryButton("Calcular Deuda");
        btnVolver = Estilos.primaryButton("Volver");
        btnVolver.setBackground(Color.GRAY);

        botones.add(btnGuardar);
        botones.add(btnCalcularDeuda);
        botones.add(btnVolver);

        // ENSAMBLAR
        main.add(header, BorderLayout.NORTH);
        main.add(periodoPanel, BorderLayout.BEFORE_FIRST_LINE);
        main.add(scroll, BorderLayout.CENTER);
        main.add(botones, BorderLayout.SOUTH);

        add(main);
    }

    // ============================================================
    // Cargar expediente existente o generar uno nuevo
    // ============================================================
    private void cargarExpediente() {
        try {
            expediente = expedienteDAO.buscarPorCiudadano(ciudadano.getIdCiudadano());

            if (expediente != null) {
                cbPeriodoInicio.setSelectedItem(expediente.getPeriodoInicio());
                cbPeriodoFin.setSelectedItem(expediente.getPeriodoFin());

                List<RegistroAnual> registros = registroDAO.listarPorExpediente(expediente.getIdExpediente());
                modeloTabla.setRegistros(registros);

            } else {
                expediente = new Expediente();
                expediente.setIdCiudadano(ciudadano.getIdCiudadano());
                expediente.setPeriodoInicio(cbPeriodoInicio.getItemAt(0));
                expediente.setPeriodoFin(cbPeriodoInicio.getItemAt(0) + 2);

                // crear registros vacíos
                List<RegistroAnual> lista = new ArrayList<>();
                for (int anio = expediente.getPeriodoInicio(); anio <= expediente.getPeriodoFin(); anio++) {
                    RegistroAnual r = new RegistroAnual();
                    r.setAnio(anio);
                    lista.add(r);
                }
                modeloTabla.setRegistros(lista);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error cargando expediente: " + ex.getMessage());
        }
    }

    // ============================================================
    // Eventos
    // ============================================================
    private void setupListeners() {

        btnGuardar.addActionListener(e -> guardarTodo());

        btnVolver.addActionListener(e -> {
            new VtnDashboardCopaci().setVisible(true);
            dispose();
        });

        btnCalcularDeuda.addActionListener(e -> {
            JOptionPane.showMessageDialog(this,
                    "Calcular deuda se integra con DeudaService.\nLuego se muestra aquí.",
                    "Información",
                    JOptionPane.INFORMATION_MESSAGE);
        });
    }

    // ============================================================
    // Guardar expediente + registros
    // ============================================================
    private void guardarTodo() {
        try {

            // Guardar expediente
            expediente.setPeriodoInicio((Integer) cbPeriodoInicio.getSelectedItem());
            expediente.setPeriodoFin((Integer) cbPeriodoFin.getSelectedItem());

            if (expediente.getIdExpediente() == 0) {
                expedienteDAO.insertar(expediente);
            } else {
                expedienteDAO.actualizar(expediente);
            }

            // Guardar registros
            for (RegistroAnual r : modeloTabla.getRegistros()) {
                r.setIdExpediente(expediente.getIdExpediente());

                if (r.getIdRegistro() == 0) registroDAO.insertar(r);
                else registroDAO.actualizar(r);
            }

            JOptionPane.showMessageDialog(this, "Expediente guardado correctamente.");

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error al guardar: " + ex.getMessage());
        }
    }
}
