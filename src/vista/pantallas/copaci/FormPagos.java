/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.copaci;


import dao.CiudadanoDAO;
import dao.PagoDAO;

import modelos.Ciudadano;
import modelos.Pago;

import vista.temas.Colores;
import vista.temas.Estilos;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class FormPagos extends JFrame {

    private JComboBox<String> cbCiudadano;
    private JComboBox<String> cbTipo;
    private JTextField txtConcepto, txtMonto;
    private JSpinner spFecha;
    private JComboBox<Integer> cbAnio;

    private JButton btnGuardar, btnCancelar;

    private final PagoDAO pagoDAO = new PagoDAO();
    private final CiudadanoDAO ciudadanoDAO = new CiudadanoDAO();

    public FormPagos() {
        initUI();
        cargarCiudadanos();
        setupListeners();
    }

    // --------------------------------------------------------
    // UI
    // --------------------------------------------------------
    private void initUI() {

        setTitle("Registro de Pagos");
        setSize(550, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Colores.BACKGROUND);

        // HEADER
        JPanel header = new JPanel();
        header.setBackground(Colores.PRIMARY);
        header.setPreferredSize(new Dimension(550, 70));

        JLabel lblTitulo = new JLabel("Registrar Pago", JLabel.CENTER);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);
        header.add(lblTitulo);

        // FORM
        JPanel form = new JPanel(new GridLayout(6, 2, 10, 10));
        form.setBackground(Colores.BACKGROUND);
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Ciudadano
        form.add(new JLabel("Ciudadano:"));
        cbCiudadano = new JComboBox<>();
        form.add(cbCiudadano);

        // Tipo
        form.add(new JLabel("Tipo de Pago:"));
        cbTipo = new JComboBox<>(new String[]{"faena", "cooperacion", "donacion"});
        form.add(cbTipo);

        // Concepto
        form.add(new JLabel("Concepto:"));
        txtConcepto = new JTextField();
        form.add(txtConcepto);

        // Monto
        form.add(new JLabel("Monto ($):"));
        txtMonto = new JTextField();
        form.add(txtMonto);

        // Fecha
        form.add(new JLabel("Fecha de Pago:"));
        spFecha = new JSpinner(new SpinnerDateModel());
        spFecha.setEditor(new JSpinner.DateEditor(spFecha, "dd/MM/yyyy"));
        form.add(spFecha);

        // Año aplica
        form.add(new JLabel("Año aplica:"));
        cbAnio = new JComboBox<>();
        int actual = LocalDate.now().getYear();
        for (int a = actual - 5; a <= actual + 2; a++) cbAnio.addItem(a);
        form.add(cbAnio);

        // BOTONES
        JPanel botones = new JPanel();
        botones.setBackground(Colores.BACKGROUND);

        btnGuardar = Estilos.primaryButton("Guardar");
        btnCancelar = Estilos.primaryButton("Cancelar");
        btnCancelar.setBackground(Color.GRAY);

        botones.add(btnGuardar);
        botones.add(btnCancelar);

        // ARMAR
        main.add(header, BorderLayout.NORTH);
        main.add(form, BorderLayout.CENTER);
        main.add(botones, BorderLayout.SOUTH);

        add(main);
    }

    // --------------------------------------------------------
    // Cargar lista de ciudadanos
    // --------------------------------------------------------
    private void cargarCiudadanos() {

        try {
            List<Ciudadano> lista = ciudadanoDAO.listarTodos();

            for (Ciudadano c : lista) {
                cbCiudadano.addItem(c.getIdCiudadano() + " - " + c.getNombre() + " " + c.getApellidos());
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error cargando ciudadanos: " + e.getMessage());
        }
    }

    // --------------------------------------------------------
    // Eventos
    // --------------------------------------------------------
    private void setupListeners() {

        // Guardar pago
        btnGuardar.addActionListener(e -> guardarPago());

        // Salir
        btnCancelar.addActionListener(e -> dispose());
    }

    // --------------------------------------------------------
    // Guardar en BD
    // --------------------------------------------------------
    private void guardarPago() {

        SwingWorker<Void, Void> worker = new SwingWorker<>() {

            @Override
            protected Void doInBackground() throws Exception {

                try {
                    Pago p = new Pago();

                    // Obtener ID del ciudadano
                    String seleccionado = cbCiudadano.getSelectedItem().toString();
                    int idCiudadano = Integer.parseInt(seleccionado.split(" - ")[0]);

                    p.setIdCiudadano(idCiudadano);
                    p.setTipo(cbTipo.getSelectedItem().toString());
                    p.setConcepto(txtConcepto.getText().trim());
                    p.setMonto(Double.parseDouble(txtMonto.getText().trim()));

                    java.util.Date fecha = (java.util.Date) spFecha.getValue();
                    p.setFechaPago(new Date(fecha.getTime()));

                    p.setAnioAplica((int) cbAnio.getSelectedItem());

                    pagoDAO.insertar(p);

                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(FormPagos.this,
                            "Error registrando pago: " + ex.getMessage(),
                            "Error", JOptionPane.ERROR_MESSAGE);
                }

                return null;
            }

            @Override
            protected void done() {
                JOptionPane.showMessageDialog(FormPagos.this,
                        "Pago registrado correctamente.",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);

                dispose();
            }
        };

        worker.execute();
    }
}
