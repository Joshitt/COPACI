/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.copaci;

import dao.PagoDAO;
import modelos.Pago;
import vista.temas.Colores;
import vista.temas.Estilos;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class VtnListaPagos extends JFrame {

    private JTable tabla;
    private DefaultTableModel modelo;

    private JComboBox<String> cbTipo;
    private JComboBox<Integer> cbAnio;
    private JTextField txtCiudadano;
    private JSpinner spDesde, spHasta;

    private JButton btnBuscar, btnLimpiar, btnNuevo;

    private final PagoDAO pagoDAO = new PagoDAO();

    public VtnListaPagos() {
        initUI();
        cargarTablaInicial();
    }

    // ============================================================
    // UI
    // ============================================================
    private void initUI() {

        setTitle("Listado de Pagos");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Colores.BACKGROUND);

        // ----------- TOP BAR DE FILTROS -----------
        JPanel filtros = new JPanel(new GridLayout(2, 5, 8, 5));
        filtros.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        filtros.setBackground(Colores.BACKGROUND);

        filtros.add(new JLabel("Ciudadano (ID):"));
        txtCiudadano = new JTextField();
        filtros.add(txtCiudadano);

        filtros.add(new JLabel("Tipo:"));
        cbTipo = new JComboBox<>(new String[]{"Todos", "faena", "cooperacion", "donacion"});
        filtros.add(cbTipo);

        filtros.add(new JLabel("Año:"));
        cbAnio = new JComboBox<>();
        int actual = LocalDate.now().getYear();
        cbAnio.addItem(0); // 0 = TODOS
        for (int a = actual - 5; a <= actual + 2; a++) cbAnio.addItem(a);
        filtros.add(cbAnio);

        // Fila de Fechas
        filtros.add(new JLabel("Desde:"));
        spDesde = new JSpinner(new SpinnerDateModel());
        spDesde.setEditor(new JSpinner.DateEditor(spDesde, "dd/MM/yyyy"));
        filtros.add(spDesde);

        filtros.add(new JLabel("Hasta:"));
        spHasta = new JSpinner(new SpinnerDateModel());
        spHasta.setEditor(new JSpinner.DateEditor(spHasta, "dd/MM/yyyy"));
        filtros.add(spHasta);

        // Botones
        btnBuscar = Estilos.primaryButton("Buscar");
        btnLimpiar = Estilos.primaryButton("Limpiar");
        btnLimpiar.setBackground(Color.GRAY);
        btnNuevo = Estilos.primaryButton("Nuevo Pago");

        filtros.add(btnBuscar);
        filtros.add(btnLimpiar);
        filtros.add(btnNuevo);

        // ----------- TABLA -----------
        String[] columnas = {"ID", "Ciudadano", "Tipo", "Concepto", "Monto", "Fecha", "Año aplica"};
        modelo = new DefaultTableModel(columnas, 0);
        tabla = new JTable(modelo);
        tabla.setRowHeight(26);

        JScrollPane scroll = new JScrollPane(tabla);

        // ----------- ARMAR -----------
        main.add(filtros, BorderLayout.NORTH);
        main.add(scroll, BorderLayout.CENTER);

        add(main);

        setupListeners();
    }

    // ============================================================
    // EVENTOS
    // ============================================================
    private void setupListeners() {

        // Buscar
        btnBuscar.addActionListener(e -> filtrar());

        // Limpiar
        btnLimpiar.addActionListener(e -> {
            txtCiudadano.setText("");
            cbTipo.setSelectedIndex(0);
            cbAnio.setSelectedIndex(0);
            cargarTablaInicial();
        });

        // Nuevo pago
        btnNuevo.addActionListener(e -> {
            new FormPagos().setVisible(true);
        });
    }

    // ============================================================
    // CARGAR DATOS
    // ============================================================
    private void cargarTablaInicial() {
        try {
            modelo.setRowCount(0);

            // Mostrar todo (opción: cargar últimos 200 pagos si quieres optimizar)
            List<Pago> lista = pagoDAO.listarPorRangoFechas(
                    Date.valueOf(LocalDate.now().minusYears(5)),
                    Date.valueOf(LocalDate.now().plusYears(1))
            );

            for (Pago p : lista) agregarFila(p);

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error cargando pagos: " + e.getMessage());
        }
    }

    private void agregarFila(Pago p) {
        modelo.addRow(new Object[]{
                p.getIdPago(),
                p.getIdCiudadano(),
                p.getTipo(),
                p.getConcepto(),
                "$" + p.getMonto(),
                p.getFechaPago(),
                p.getAnioAplica()
        });
    }

    // ============================================================
    // FILTROS
    // ============================================================
    private void filtrar() {

        SwingWorker<Void, Pago> worker = new SwingWorker<>() {

            @Override
            protected Void doInBackground() throws Exception {

                modelo.setRowCount(0);

                Integer idCiudadano = null;

                if (!txtCiudadano.getText().trim().isEmpty()) {
                    try {
                        idCiudadano = Integer.parseInt(txtCiudadano.getText().trim());
                    } catch (Exception ignore) {
                        JOptionPane.showMessageDialog(VtnListaPagos.this,
                                "ID de ciudadano inválido",
                                "Advertencia", JOptionPane.WARNING_MESSAGE);
                        return null;
                    }
                }

                String tipo = cbTipo.getSelectedItem().toString();
                int anio = (int) cbAnio.getSelectedItem();

                java.util.Date f1 = (java.util.Date) spDesde.getValue();
                java.util.Date f2 = (java.util.Date) spHasta.getValue();

                List<Pago> lista;

                // ----- FILTROS -----
                if (idCiudadano != null && anio != 0) {
                    lista = pagoDAO.listarPorCiudadanoYAnio(idCiudadano, anio);

                } else if (idCiudadano != null) {
                    lista = pagoDAO.listarPorCiudadano(idCiudadano);

                } else {
                    lista = pagoDAO.listarPorRangoFechas(
                            new Date(f1.getTime()),
                            new Date(f2.getTime())
                    );
                }

                // FILTRO POR TIPO (aplicado en memoria)
                for (Pago p : lista) {
                    if (!tipo.equals("Todos") && !p.getTipo().equals(tipo)) continue;
                    if (anio != 0 && p.getAnioAplica() != anio) continue;

                    publish(p);
                }

                return null;
            }

            @Override
            protected void process(List<Pago> chunks) {
                for (Pago p : chunks) agregarFila(p);
            }
        };

        worker.execute();
    }
}

