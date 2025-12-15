package org.example;

import org.example.gui.VistaPrincipal;
import org.example.persistencia.ConexionMongo;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Probar conexión a MongoDB
        System.out.println("🔗 Probando conexión a MongoDB Atlas...");
        boolean conexionExitosa = ConexionMongo.probarConexion();

        // Ejecutar interfaz gráfica en el EDT
        SwingUtilities.invokeLater(() -> {
            VistaPrincipal ventana = new VistaPrincipal();
            ventana.setVisible(true);

            if (conexionExitosa) {
                JOptionPane.showMessageDialog(ventana,
                        "Conexión a MongoDB establecida\n" +
                                "Base de datos: DevRentalDB\n" +
                                "Los alquileres se guardarán en la nube",
                        "Conexión Exitosa",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(ventana,
                        "No se pudo conectar a MongoDB\n" +
                                "Los datos se guardarán solo en memoria",
                        "Advertencia de Conexión",
                        JOptionPane.WARNING_MESSAGE);
            }
        });
    }
}