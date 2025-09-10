import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;


class Usuario {
    private String nombre;

    public Usuario(String nombre) {
        this.nombre = nombre;
    }

    public String getSaludo() {
        return "Hola: " + nombre;
    }
}

public class Main {
    private static JFrame ventana;
    private static JTextField campoTexto;
    private static JButton botonSaludar;
    private static JButton botonLimpiar;
    private static JLabel etiquetaSaludo;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            configurarVentana();
            configurarComponentes();
            manejarEventos();
            mostrarVentana();
        });
    }

    private static void configurarVentana() {
        ventana = new JFrame("App de Saludo ICC490");
        ventana.setSize(450, 250);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(null);
        ventana.getContentPane().setBackground(new Color(144, 238, 144));
    }

    private static void configurarComponentes() {
        campoTexto = new JTextField();
        campoTexto.setBounds(50, 50, 250, 30);
        campoTexto.setFont(new Font("Arial", Font.PLAIN, 16));

        botonSaludar = new JButton("Saludar");
        botonSaludar.setBounds(310, 50, 100, 30);
        botonSaludar.setFont(new Font("Arial", Font.BOLD, 14));

        botonLimpiar = new JButton("Limpiar");
        botonLimpiar.setBounds(310, 90, 100, 30);
        botonLimpiar.setFont(new Font("Arial", Font.BOLD, 14));

        etiquetaSaludo = new JLabel();
        etiquetaSaludo.setBounds(50, 120, 350, 30);
        etiquetaSaludo.setFont(new Font("Arial", Font.ITALIC, 18));
    }

    private static void manejarEventos() {
        botonSaludar.addActionListener(e -> {
            saludarUsuario();
        });

        campoTexto.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    botonSaludar.doClick(); // Simula el clic en el botón
                }
            }
        });

        botonLimpiar.addActionListener(e -> {
            campoTexto.setText("");
            etiquetaSaludo.setText("");
        });
    }

    private static void saludarUsuario() {
        String nombre = campoTexto.getText().trim();
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(ventana, "ingresa tu nombre.", "Error de Validación", JOptionPane.WARNING_MESSAGE);
        } else {
            Usuario usuario = new Usuario(nombre);
            etiquetaSaludo.setText(usuario.getSaludo());
        }
    }


    private static void mostrarVentana() {
        ventana.add(campoTexto);
        ventana.add(botonSaludar);
        ventana.add(botonLimpiar);
        ventana.add(etiquetaSaludo);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}