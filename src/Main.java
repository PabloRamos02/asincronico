import javax.swing.*;
import java.awt.event.ActionListener;

public class Main {
    private static JFrame ventana;
    private static JTextField campoTexto;
    private static JButton botonSaludar;
    private static JLabel etiquetaSaludo;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            crearVentana();
            crearComponentes();
            configurarEventos();
            mostrarVentana();
        });
    }

    private static void crearVentana() {
        ventana = new JFrame("App de Saludo ICC490");
        ventana.setSize(400, 200);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(null);
    }

    private static void crearComponentes() {
        campoTexto = new JTextField();
        campoTexto.setBounds(50, 30, 200, 25);
        botonSaludar = new JButton("Saludar");
        botonSaludar.setBounds(270, 30, 100, 25);
        etiquetaSaludo = new JLabel("");
        etiquetaSaludo.setBounds(50, 80, 300, 25);
    }

    private static void configurarEventos() {
        botonSaludar.addActionListener(e -> {
            String nombre = campoTexto.getText();
            if (nombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(ventana, "Por favor tu nombre.");
                etiquetaSaludo.setText(""); // Opcional: limpia el texto si el campo está vacío.
            } else {
                etiquetaSaludo.setText("Hola: " + nombre);
            }
        });
    }

    private static void mostrarVentana() {
        ventana.add(campoTexto);
        ventana.add(botonSaludar);
        ventana.add(etiquetaSaludo);
        ventana.setLocationRelativeTo(null);
        ventana.setVisible(true);
    }
}