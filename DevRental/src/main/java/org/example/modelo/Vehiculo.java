package org.example.modelo;

import java.io.Serializable;

public abstract class Vehiculo implements Facturable, Serializable {
    protected String placa;
    protected String marca;
    protected String modelo;
    protected int anio;
    protected double precioPorDia;
    protected boolean disponible;

    public Vehiculo(String placa, String marca, String modelo,
                    int anio, double precioPorDia) {
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.anio = anio;
        this.precioPorDia = precioPorDia;
        this.disponible = true;
    }

    // Método abstracto
    public abstract String getInfoDetallada();

    // Getters y setters
    public String getPlaca() { return placa; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public int getAnio() { return anio; }
    public double getPrecioPorDia() { return precioPorDia; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }

    @Override
    public String toString() {
        return marca + " " + modelo + " (" + placa + ")" +
                (disponible ? " - Disponible" : " - No Disponible");
    }

    @Override
    public double calcularCostoTotal(int dias) {
        return precioPorDia * dias;
    }

    @Override
    public String generarFactura(int dias) {
        return String.format("""
            ========= FACTURA =========
            Vehículo: %s %s (%d)
            Placa: %s
            Días alquilados: %d
            Precio por día: $%.2f
            Costo total: $%.2f
            ===========================
            """, marca, modelo, anio, placa, dias, precioPorDia, calcularCostoTotal(dias));
    }
}