package org.example.modelo;

public interface Facturable {
    double calcularCostoTotal(int dias);
    String generarFactura(int dias);
}