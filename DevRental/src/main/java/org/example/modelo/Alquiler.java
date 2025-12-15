package org.example.modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Alquiler {
    private String id;
    private Cliente cliente;
    private Vehiculo vehiculo;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private int dias;
    private double costoTotal;
    private boolean activo;

    public Alquiler(Cliente cliente, Vehiculo vehiculo, int dias) {
        this.id = "ALQ" + System.currentTimeMillis();
        this.cliente = cliente;
        this.vehiculo = vehiculo;
        this.fechaInicio = LocalDate.now();
        this.fechaFin = fechaInicio.plusDays(dias);
        this.dias = dias;
        this.costoTotal = vehiculo.calcularCostoTotal(dias);
        this.activo = true;
        this.vehiculo.setDisponible(false);
    }

    // Getters
    public String getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Vehiculo getVehiculo() { return vehiculo; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public LocalDate getFechaFin() { return fechaFin; }
    public int getDias() { return dias; }
    public double getCostoTotal() { return costoTotal; }
    public boolean isActivo() { return activo; }

    public void finalizarAlquiler() {
        this.activo = false;
        this.vehiculo.setDisponible(true);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        return String.format("""
            Alquiler ID: %s
            Cliente: %s
            Vehículo: %s
            Fecha inicio: %s
            Fecha fin: %s
            Días: %d
            Costo total: $%.2f
            Estado: %s
            """, id, cliente.getNombre(), vehiculo.toString(),
                fechaInicio.format(formatter), fechaFin.format(formatter),
                dias, costoTotal, activo ? "Activo" : "Finalizado");
    }
}