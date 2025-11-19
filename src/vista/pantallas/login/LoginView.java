/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista.pantallas.login;

import logica.LoginService;
import modelos.Usuario;
import seguridad.SessionManager;
import vista.temas.Colores;
import vista.temas.Estilos;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame
{

    private JTextField txtUsuario;
    private JPasswordField txtPassword;
    private JButton btnIngresar;

    private final LoginService loginService;

    public LoginView()
    {
        loginService = new LoginService();

        initUI();
        setupListeners();
    }

    private void initUI()
    {
        setTitle("Acceso al Sistema - COPACI");
        setSize(400, 350);
        setResizable(false);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Fondo general
        JPanel panelPrincipal = new JPanel(new BorderLayout());
        panelPrincipal.setBackground(Colores.BACKGROUND);

        // Panel central tipo "tarjeta"
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(Colores.CARD);
        card.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        // Título
        JLabel lblTitulo = new JLabel("Iniciar Sesión", JLabel.CENTER);
        lblTitulo.setFont(Estilos.fontTitle());
        lblTitulo.setForeground(Colores.PRIMARY);
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Espacio
        card.add(lblTitulo);
        card.add(Box.createVerticalStrut(25));

        // Etiqueta usuario
        JLabel lblUsuario = new JLabel("Usuario:");
        lblUsuario.setFont(Estilos.fontLabel());
        lblUsuario.setForeground(Colores.TEXT_PRIMARY);
        card.add(lblUsuario);

        // Campo usuario
        txtUsuario = Estilos.textField();
        card.add(txtUsuario);
        card.add(Box.createVerticalStrut(15));

        // Etiqueta contraseña
        JLabel lblPassword = new JLabel("Contraseña:");
        lblPassword.setFont(Estilos.fontLabel());
        lblPassword.setForeground(Colores.TEXT_PRIMARY);
        card.add(lblPassword);

        // Campo contraseña
        txtPassword = Estilos.passwordField();
        card.add(txtPassword);
        card.add(Box.createVerticalStrut(25));

        // Botón
        btnIngresar = Estilos.primaryButton("Ingresar");
        btnIngresar.setAlignmentX(Component.CENTER_ALIGNMENT);
        card.add(btnIngresar);

        // Agregar al panel principal
        panelPrincipal.add(card, BorderLayout.CENTER);
        add(panelPrincipal);
    }

    private void setupListeners()
    {
        btnIngresar.addActionListener(e -> intentarLogin());
    }

    private void intentarLogin()
    {
        String usuario = txtUsuario.getText().trim();
        String password = String.valueOf(txtPassword.getPassword()).trim();

        try
        {
            Usuario u = loginService.login(usuario, password);

            JOptionPane.showMessageDialog(this,
                    "Bienvenido, " + u.getUsername() + " (" + u.getRolNombre() + ")",
                    "Acceso concedido",
                    JOptionPane.INFORMATION_MESSAGE
            );

            // Abrir ventana de inicio (después la programamos)
            new vista.pantallas.inicio.VtnInicio().setVisible(true);
            this.dispose();

        } catch (Exception ex)
        {
            JOptionPane.showMessageDialog(this,
                    ex.getMessage(),
                    "Error de acceso",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
