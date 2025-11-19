/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.copaci;

import dao.CiudadanoDAO;
import modelos.Ciudadano;
import vista.pantallas.copaci.VtnDashboardCopaci;
import vista.temas.Colores;
import vista.temas.Estilos;

import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class FormCiudadano extends JFrame
{

    private JTextField txtNombre, txtApellidos, txtFechaNac, txtLugarNac, txtDomicilio,
            txtTelefono, txtOcupacion, txtEstudios, txtCertificado;

    private JComboBox<String> cbEstadoCivil, cbTipo, cbCategoria;

    private JCheckBox chkOriginario;

    private JButton btnGuardar, btnCancelar, btnVolver;

    private Ciudadano ciudadanoEdit = null; // para edición
    private final CiudadanoDAO ciudadanoDAO = new CiudadanoDAO();

    public FormCiudadano()
    {
        initUI();
        setupListeners();
    }

    public FormCiudadano(Ciudadano c)
    {
        this.ciudadanoEdit = c;
        initUI();
        cargarDatos(c);
        setupListeners();
    }

    private void initUI()
    {
        setTitle("Formulario de Habitante");
        setSize(700, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setResizable(false);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Colores.BACKGROUND);

        // =========================================================
        // HEADER
        // =========================================================
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(Colores.PRIMARY);
        header.setPreferredSize(new Dimension(700, 70));

        JLabel lblTitulo = new JLabel(
                ciudadanoEdit == null ? "Registrar Habitante" : "Editar Habitante",
                JLabel.CENTER
        );
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblTitulo.setForeground(Color.WHITE);
        header.add(lblTitulo, BorderLayout.CENTER);

        // =========================================================
        // FORMULARIO
        // =========================================================
        JPanel form = new JPanel();
        form.setLayout(new GridLayout(13, 2, 12, 12));
        form.setBackground(Colores.BACKGROUND);
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Campos
        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtFechaNac = new JTextField("dd/mm/aaaa");
        txtLugarNac = new JTextField();
        txtDomicilio = new JTextField();
        txtTelefono = new JTextField();
        txtOcupacion = new JTextField();
        txtEstudios = new JTextField();
        txtCertificado = new JTextField();

        cbEstadoCivil = new JComboBox<>(new String[]
        {
            "Soltero", "Casado", "Unión libre", "Divorciado"
        });
        cbTipo = new JComboBox<>(new String[]
        {
            "Normal", "Exteriormente"
        });
        cbCategoria = new JComboBox<>(new String[]
        {
            "normal", "estudiante", "madre_soltera"
        });

        chkOriginario = new JCheckBox("Originario de Almaya");
        chkOriginario.setBackground(Colores.BACKGROUND);

        // Agregar campos al formulario
        form.add(new JLabel("Nombre:"));
        form.add(txtNombre);

        form.add(new JLabel("Apellidos:"));
        form.add(txtApellidos);

        form.add(new JLabel("Fecha nacimiento (dd/mm/aaaa):"));
        form.add(txtFechaNac);

        form.add(new JLabel("Lugar de nacimiento:"));
        form.add(txtLugarNac);

        form.add(new JLabel("Estado civil:"));
        form.add(cbEstadoCivil);

        form.add(new JLabel("Ocupación:"));
        form.add(txtOcupacion);

        form.add(new JLabel("Grado de estudios:"));
        form.add(txtEstudios);

        form.add(new JLabel("Domicilio:"));
        form.add(txtDomicilio);

        form.add(new JLabel("Teléfono:"));
        form.add(txtTelefono);

        form.add(new JLabel("Originario Almaya:"));
        form.add(chkOriginario);

        form.add(new JLabel("N° Certificado Comunal:"));
        form.add(txtCertificado);

        form.add(new JLabel("Tipo:"));
        form.add(cbTipo);

        form.add(new JLabel("Categoría:"));
        form.add(cbCategoria);

        // =========================================================
        // BOTONES
        // =========================================================
        JPanel botones = new JPanel();
        botones.setBackground(Colores.BACKGROUND);

        btnGuardar = Estilos.primaryButton("Guardar");
        btnCancelar = Estilos.primaryButton("Cancelar");
        btnVolver = Estilos.primaryButton("Volver");
        btnVolver.setBackground(Color.GRAY);

        botones.add(btnGuardar);
        botones.add(btnCancelar);
        botones.add(btnVolver);

        // Unir todo
        main.add(header, BorderLayout.NORTH);
        main.add(form, BorderLayout.CENTER);
        main.add(botones, BorderLayout.SOUTH);

        add(main);
    }

    private void cargarDatos(Ciudadano c)
    {
        txtNombre.setText(c.getNombre());
        txtApellidos.setText(c.getApellidos());
        LocalDate ld = c.getFechaNacimiento().toLocalDate();
        txtFechaNac.setText(ld.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));

        txtLugarNac.setText(c.getLugarNacimiento());
        txtDomicilio.setText(c.getDomicilio());
        txtTelefono.setText(c.getTelefono());
        txtOcupacion.setText(c.getOcupacion());
        txtEstudios.setText(c.getGradoEstudios());
        chkOriginario.setSelected(c.isOriginarioAlmaya());
        txtCertificado.setText(c.getCertificadoNumero());
        cbTipo.setSelectedItem(c.getTipo());
        cbCategoria.setSelectedItem(c.getCategoria());
    }

    private void setupListeners()
    {

        btnGuardar.addActionListener(e -> guardar());

        btnCancelar.addActionListener(e -> limpiar());

        btnVolver.addActionListener(e ->
        {
            new VtnDashboardCopaci().setVisible(true);
            dispose();
        });
    }

    private java.sql.Date parseFecha(String text) throws Exception
    {

        if (text == null || text.trim().isEmpty())
        {
            throw new Exception("Debe ingresar una fecha.");
        }

        text = text.trim();

        // Caso: ingreso sin diagonales → "05052003"
        if (text.matches("\\d{8}"))
        {
            text = text.substring(0, 2) + "/"
                    + text.substring(2, 4) + "/"
                    + text.substring(4);
        }

        // Reemplazar guiones por diagonales
        text = text.replace("-", "/");

        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        try
        {
            LocalDate ld = LocalDate.parse(text, fmt);
            return java.sql.Date.valueOf(ld);
        } catch (Exception e)
        {
            throw new Exception("Formato de fecha incorrecto. Usa dd/MM/yyyy");
        }
    }

    private void guardar()
    {

        try
        {

            Ciudadano c = ciudadanoEdit == null ? new Ciudadano() : ciudadanoEdit;

            c.setNombre(txtNombre.getText());
            c.setApellidos(txtApellidos.getText());

            // Fecha
            /*
            String fechaStr = txtFechaNac.getText();
            LocalDate ld = LocalDate.parse(
                    fechaStr.replace("/", "-") // convierte dd/mm/yyyy a dd-mm-yyyy
            );
            c.setFechaNacimiento(Date.valueOf(ld));*/
            c.setFechaNacimiento(parseFecha(txtFechaNac.getText()));

            c.setLugarNacimiento(txtLugarNac.getText());
            c.setDomicilio(txtDomicilio.getText());
            c.setTelefono(txtTelefono.getText());
            c.setOcupacion(txtOcupacion.getText());
            c.setGradoEstudios(txtEstudios.getText());
            c.setOriginarioAlmaya(chkOriginario.isSelected());
            c.setCertificadoNumero(txtCertificado.getText());
            c.setTipo(cbTipo.getSelectedItem().toString());
            c.setCategoria(cbCategoria.getSelectedItem().toString());

            if (ciudadanoEdit == null)
            {
                ciudadanoDAO.insertar(c);
                JOptionPane.showMessageDialog(this, "Habitante registrado correctamente");
            } else
            {
                ciudadanoDAO.actualizar(c);
                JOptionPane.showMessageDialog(this, "Habitante actualizado");
            }

            limpiar();

        } catch (Exception ex)
        {
            JOptionPane.showMessageDialog(
                    this,
                    "Error: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void limpiar()
    {
        txtNombre.setText("");
        txtApellidos.setText("");
        txtFechaNac.setText("dd/mm/aaaa");
        txtLugarNac.setText("");
        txtDomicilio.setText("");
        txtTelefono.setText("");
        txtOcupacion.setText("");
        txtEstudios.setText("");
        txtCertificado.setText("");
        chkOriginario.setSelected(false);
    }
}
