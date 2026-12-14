package ui;

import data.GestorEntidades;
import model.Direccion;
import model.GuiaTuristico;
import model.Vehiculo;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.GridLayout;

public class VentanaEntidades extends JFrame {
    private final GestorEntidades gestor = new GestorEntidades();
    private final JTextArea areaResumen = new JTextArea();

    public VentanaEntidades() {
        setTitle("Llanquihue Tour - Registro de entidades");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(760, 480);
        setLocationRelativeTo(null);

        JPanel botones = new JPanel();
        JButton botonGuia = new JButton("Agregar guía");
        JButton botonVehiculo = new JButton("Agregar vehículo");
        botones.add(botonGuia);
        botones.add(botonVehiculo);

        areaResumen.setEditable(false);
        areaResumen.setLineWrap(true);
        areaResumen.setWrapStyleWord(true);
        add(botones, BorderLayout.NORTH);
        add(new JScrollPane(areaResumen), BorderLayout.CENTER);

        botonGuia.addActionListener(evento -> agregarGuia());
        botonVehiculo.addActionListener(evento -> agregarVehiculo());
        actualizarResumen();
    }

    private void agregarGuia() {
        String[] datos = pedirDatos("Nuevo guía turístico", "RUT (ej. 15432109-K)", "Nombre",
                "Teléfono", "Calle", "Número", "Ciudad", "Región", "Cargo",
                "Sueldo base", "Idioma", "Especialidad");
        if (datos == null) return;

        try {
            Direccion direccion = new Direccion(datos[3], datos[4], datos[5], datos[6]);
            GuiaTuristico guia = new GuiaTuristico(datos[0], datos[1], datos[2], direccion,
                    datos[7], Double.parseDouble(datos[8]), datos[9], datos[10]);
            gestor.agregar(guia);
            actualizarResumen();
        } catch (IllegalArgumentException error) {
            mostrarError("Revisa los datos del guía: " + error.getMessage());
        }
    }

    private void agregarVehiculo() {
        String[] datos = pedirDatos("Nuevo vehículo", "Patente", "Modelo", "Año");
        if (datos == null) return;

        try {
            gestor.agregar(new Vehiculo(datos[0], datos[1], Integer.parseInt(datos[2])));
            actualizarResumen();
        } catch (IllegalArgumentException error) {
            mostrarError("Revisa los datos del vehículo: " + error.getMessage());
        }
    }

    private String[] pedirDatos(String titulo, String... etiquetas) {
        JPanel formulario = new JPanel(new GridLayout(etiquetas.length, 2, 6, 6));
        JTextField[] campos = new JTextField[etiquetas.length];
        for (int i = 0; i < etiquetas.length; i++) {
            campos[i] = new JTextField(18);
            formulario.add(new javax.swing.JLabel(etiquetas[i]));
            formulario.add(campos[i]);
        }

        int opcion = JOptionPane.showConfirmDialog(this, new JScrollPane(formulario), titulo,
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        if (opcion != JOptionPane.OK_OPTION) return null;

        String[] datos = new String[campos.length];
        for (int i = 0; i < campos.length; i++) {
            datos[i] = campos[i].getText().trim();
            if (datos[i].isEmpty()) {
                mostrarError("Completa todos los campos.");
                return null;
            }
        }
        return datos;
    }

    private void actualizarResumen() {
        areaResumen.setText(gestor.mostrarResumen());
        areaResumen.setCaretPosition(0);
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Datos inválidos", JOptionPane.ERROR_MESSAGE);
    }
}