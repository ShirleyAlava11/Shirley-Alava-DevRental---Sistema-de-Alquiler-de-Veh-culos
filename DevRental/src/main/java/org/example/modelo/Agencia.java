package org.example.modelo;

import java.util.ArrayList;
import java.util.List;

public class Agencia {
    private String nombre;
    private List<Vehiculo> vehiculos;
    private List<Alquiler> alquileres;

    public Agencia(String nombre) {
        this.nombre = nombre;
        this.vehiculos = new ArrayList<>();
        this.alquileres = new ArrayList<>();
        cargarVehiculos();
    }

    private void cargarVehiculos() {
        // Autos - 5 modelos con 5 unidades cada uno
        for (int i = 1; i <= 5; i++) {
            vehiculos.add(new Automovil("TCR-00" + i, "Toyota", "Corolla", 2022, 45.0, 4, "Automatica", true));
        }

        for (int i = 1; i <= 5; i++) {
            vehiculos.add(new Automovil("HCV-00" + i, "Honda", "Civic", 2023, 50.0, 4, "Manual", true));
        }

        for (int i = 1; i <= 5; i++) {
            vehiculos.add(new Automovil("MZ3-00" + i, "Mazda", "Mazda3", 2023, 48.0, 4, "Automatica", true));
        }

        for (int i = 1; i <= 5; i++) {
            vehiculos.add(new Automovil("CSP-00" + i, "Chevrolet", "Spark", 2021, 35.0, 4, "Manual", false));
        }

        for (int i = 1; i <= 5; i++) {
            vehiculos.add(new Automovil("HAC-00" + i, "Hyundai", "Accent", 2022, 40.0, 4, "Automatica", true));
        }

        // Motos - 3 modelos con 5 unidades cada uno
        for (int i = 1; i <= 5; i++) {
            vehiculos.add(new Motocicleta("YMT-00" + i, "Yamaha", "MT-07", 2021, 30.0, 689, "Deportiva"));
        }

        for (int i = 1; i <= 5; i++) {
            vehiculos.add(new Motocicleta("HCB-00" + i, "Honda", "CB190R", 2022, 25.0, 184, "Naked"));
        }

        for (int i = 1; i <= 5; i++) {
            vehiculos.add(new Motocicleta("SGN-00" + i, "Suzuki", "GN125", 2020, 20.0, 124, "Cruiser"));
        }
    }

    public List<Vehiculo> getVehiculosDisponibles() {
        List<Vehiculo> disponibles = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            if (v.isDisponible()) {
                disponibles.add(v);
            }
        }
        return disponibles;
    }

    public List<Vehiculo> getVehiculosPorModelo(String modelo) {
        List<Vehiculo> resultado = new ArrayList<>();
        for (Vehiculo v : vehiculos) {
            if (v.getModelo().equalsIgnoreCase(modelo)) {
                resultado.add(v);
            }
        }
        return resultado;
    }

    public Alquiler registrarAlquiler(Cliente cliente, Vehiculo vehiculo, int dias) {
        if (!vehiculo.isDisponible()) {
            throw new IllegalStateException("El vehiculo no esta disponible");
        }

        Alquiler alquiler = new Alquiler(cliente, vehiculo, dias);
        alquileres.add(alquiler);
        return alquiler;
    }

    public String getNombre() {
        return nombre;
    }

    public List<Vehiculo> getVehiculos() {
        return vehiculos;
    }

    public List<Alquiler> getAlquileres() {
        return alquileres;
    }
}