package org.example.modelo;

public class Motocicleta extends Vehiculo {
    private int cilindrada;
    private String tipo;

    public Motocicleta(String placa, String marca, String modelo,
                       int anio, double precioPorDia,
                       int cilindrada, String tipo) {
        super(placa, marca, modelo, anio, precioPorDia);
        this.cilindrada = cilindrada;
        this.tipo = tipo;
    }

    @Override
    public String getInfoDetallada() {
        return String.format("""
            MOTOCICLETA
            Marca: %s
            Modelo: %s
            Año: %d
            Placa: %s
            Cilindrada: %d cc
            Tipo: %s
            Precio/día: $%.2f
            Estado: %s
            """, marca, modelo, anio, placa, cilindrada,
                tipo, precioPorDia, disponible ? "Disponible" : "No Disponible");
    }
}