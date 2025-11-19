package vista.temas;

import javax.swing.*;
import java.awt.*;

public class Estilos
{

    public static Font fontTitle()
    {
        return new Font("Segoe UI", Font.BOLD, 30);  // más grande para encabezados
    }

    public static Font fontLabel()
    {
        return new Font("Segoe UI", Font.PLAIN, 16);
    }

    public static JButton primaryButton(String text)
    {
        JButton btn = new JButton(text);
        btn.setBackground(Colores.PRIMARY);
        btn.setForeground(Color.WHITE);

        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 16));

        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        return btn;
    }

    public static JButton bigButton(String text)
    {
        JButton btn = new JButton(text);
        btn.setBackground(Colores.PRIMARY);
        btn.setForeground(Color.WHITE);

        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btn.setPreferredSize(new Dimension(230, 60));

        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    public static JTextField textField()
    {
        JTextField txt = new JTextField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txt.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Colores.PRIMARY_LIGHT, 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return txt;
    }

    public static JPasswordField passwordField()
    {
        JPasswordField txt = new JPasswordField();
        txt.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        txt.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Colores.PRIMARY_LIGHT, 1),
                BorderFactory.createEmptyBorder(5, 8, 5, 8)
        ));
        return txt;
    }
}
