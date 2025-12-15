package org.example.gui;

import org.example.modelo.*;
import org.example.persistencia.GestorAlquileresMongo;
import org.bson.Document;

import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class VistaPrincipal extends JFrame {
    private Agencia agencia;
    private GestorAlquileresMongo gestorMongo;

    // Componentes
    private JTextField txtNombre;
    private JTextField txtCedula;
    private JTextField txtTelefono;
    private JTextField txtEmail;
    private JTextField txtLicencia;
    private JComboBox<String> comboModelos;
    private JComboBox<Vehiculo> comboVehiculos;
    private JTextField txtDias;
    private JTextArea txtResultado;
    private JButton btnRegistrar;
    private JButton btnVerAlquileres;
    private JButton btnLimpiar;
    private JTextField txtFecha;
    private JLabel txtTitulo;

    public VistaPrincipal() {
        this.agencia = new Agencia("DevRental");
        this.gestorMongo = new GestorAlquileresMongo();
        inicializarComponentes();
        configurarVentana();
    }

    private void inicializarComponentes() {
        setTitle("Sistema de Alquiler - DevRental");
        setLayout(new BorderLayout());

        // Panel del formulario
        JPanel panelFormulario = new JPanel();
        panelFormulario.setLayout(new GridLayout(9, 2, 5, 5));
        panelFormulario.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Campos del cliente
        panelFormulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField();
        panelFormulario.add(txtNombre);

        panelFormulario.add(new JLabel("Cedula:"));
        txtCedula = new JTextField();
        panelFormulario.add(txtCedula);

        panelFormulario.add(new JLabel("Telefono:"));
        txtTelefono = new JTextField();
        panelFormulario.add(txtTelefono);

        panelFormulario.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        panelFormulario.add(txtEmail);

        panelFormulario.add(new JLabel("Licencia:"));
        txtLicencia = new JTextField();
        panelFormulario.add(txtLicencia);

        // Campos del vehículo
        panelFormulario.add(new JLabel("Modelo:"));
        comboModelos = new JComboBox<>();
        comboModelos.addItem("-- Seleccione --");
        comboModelos.addItem("Toyota Corolla");
        comboModelos.addItem("Honda Civic");
        comboModelos.addItem("Mazda Mazda3");
        comboModelos.addItem("Chevrolet Spark");
        comboModelos.addItem("Hyundai Accent");
        comboModelos.addItem("Yamaha MT-07");
        comboModelos.addItem("Honda CB190R");
        comboModelos.addItem("Suzuki GN125");
        panelFormulario.add(comboModelos);

        panelFormulario.add(new JLabel("Vehiculo (Placa):"));
        comboVehiculos = new JComboBox<>();
        panelFormulario.add(comboVehiculos);

        panelFormulario.add(new JLabel("Fecha:"));
        JTextField txtFecha = new JTextField(LocalDate.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
        txtFecha.setEditable(false);
        panelFormulario.add(txtFecha);

        panelFormulario.add(new JLabel("Dias:"));
        txtDias = new JTextField();
        panelFormulario.add(txtDias);

        add(panelFormulario, BorderLayout.NORTH);

        // Botones
        JPanel panelBotones = new JPanel();
        btnRegistrar = new JButton("Registrar Alquiler");
        btnLimpiar = new JButton("Limpiar");
        btnVerAlquileres = new JButton("Ver Alquileres");

        panelBotones.add(btnRegistrar);
        panelBotones.add(btnLimpiar);
        panelBotones.add(btnVerAlquileres);

        add(panelBotones, BorderLayout.CENTER);

        // Area de resultados
        txtResultado = new JTextArea(15, 40);
        txtResultado.setEditable(false);
        JScrollPane scroll = new JScrollPane(txtResultado);
        add(scroll, BorderLayout.SOUTH);

        // Eventos
        comboModelos.addActionListener(e -> cargarVehiculos());
        btnRegistrar.addActionListener(e -> registrar());
        btnLimpiar.addActionListener(e -> limpiar());
        btnVerAlquileres.addActionListener(e -> verAlquileres());

        // Mensaje inicial
        txtResultado.setText("Bienvenido a DevRental\n\n");
        txtResultado.append("Vehiculos disponibles: 40\n");
        txtResultado.append("- 25 Autos\n");
        txtResultado.append("- 15 Motos\n");
    }

    private void cargarVehiculos() {
        String modelo = (String) comboModelos.getSelectedItem();
        comboVehiculos.removeAllItems();

        if (modelo == null || modelo.equals("-- Seleccione --")) {
            return;
        }

        // Extraer solo el modelo (ej: "Corolla" de "Toyota Corolla")
        String[] partes = modelo.split(" ");
        String modeloBuscar = partes[partes.length - 1];

        List<Vehiculo> vehiculos = agencia.getVehiculosPorModelo(modeloBuscar).stream()
                .filter(Vehiculo::isDisponible)
                .toList();

        for (Vehiculo v : vehiculos) {
            comboVehiculos.addItem(v);
        }

        if (vehiculos.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No hay vehiculos disponibles");
        }
    }

    private void registrar() {
        try {
            // Validar datos
            String nombre = txtNombre.getText().trim();
            String cedula = txtCedula.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String email = txtEmail.getText().trim();
            String licencia = txtLicencia.getText().trim();

            if (nombre.isEmpty() || cedula.isEmpty() || telefono.isEmpty() ||
                    email.isEmpty() || licencia.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Llene todos los campos");
                return;
            }

            if (comboVehiculos.getSelectedItem() == null) {
                JOptionPane.showMessageDialog(this, "Seleccione un vehiculo");
                return;
            }

            String strDias = txtDias.getText().trim();
            if (strDias.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Ingrese los dias");
                return;
            }

            int dias = Integer.parseInt(strDias);
            if (dias <= 0) {
                JOptionPane.showMessageDialog(this, "Dias debe ser mayor a 0");
                return;
            }

            // Crear cliente y registrar
            Cliente cliente = new Cliente(cedula, nombre, telefono, email, licencia);
            Vehiculo vehiculo = (Vehiculo) comboVehiculos.getSelectedItem();

            Alquiler alquiler = agencia.registrarAlquiler(cliente, vehiculo, dias);
            gestorMongo.guardarAlquiler(alquiler);

            // Mostrar resultado
            txtResultado.setText("ALQUILER REGISTRADO\n\n");
            txtResultado.append(alquiler.toString());
            txtResultado.append("\n" + vehiculo.generarFactura(dias));

            JOptionPane.showMessageDialog(this,
                    "Alquiler registrado\nID: " + alquiler.getId());

            limpiar();
            cargarVehiculos();

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Dias debe ser un numero");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }

    private void verAlquileres() {
        try {
            List<Document> alquileres = gestorMongo.obtenerTodosAlquileres();

            txtResultado.setText("ALQUILERES REGISTRADOS\n");
            txtResultado.append("Total: " + alquileres.size() + "\n\n");

            if (alquileres.isEmpty()) {
                txtResultado.append("No hay alquileres\n");
            } else {
                int num = 1;
                for (Document doc : alquileres) {
                    txtResultado.append("Alquiler #" + num + "\n");
                    txtResultado.append("ID: " + doc.getString("_id") + "\n");

                    Document cliente = doc.get("cliente", Document.class);
                    txtResultado.append("Cliente: " + cliente.getString("nombre") + "\n");

                    Document vehiculo = doc.get("vehiculo", Document.class);
                    txtResultado.append("Vehiculo: " + vehiculo.getString("marca") + " " +
                            vehiculo.getString("modelo") + "\n");
                    txtResultado.append("Placa: " + vehiculo.getString("placa") + "\n");
                    txtResultado.append("Dias: " + doc.getInteger("dias") + "\n");
                    txtResultado.append("Costo: $" + doc.getDouble("costoTotal") + "\n");
                    txtResultado.append("----------------------------\n");
                    num++;
                }
            }
        } catch (Exception e) {
            txtResultado.setText("ERROR AL CONSULTAR\n");
            txtResultado.append(e.getMessage());
        }
    }

    private void limpiar() {
        txtNombre.setText("");
        txtCedula.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        txtLicencia.setText("");
        txtDias.setText("");
        comboModelos.setSelectedIndex(0);
        comboVehiculos.removeAllItems();
    }

    private void configurarVentana() {
        setSize(650, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
}