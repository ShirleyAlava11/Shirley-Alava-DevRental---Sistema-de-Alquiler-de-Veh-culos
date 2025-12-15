package org.example.modelo;

public class Automovil extends Vehiculo {
    private int numPuertas;
    private String tipoTransmision;
    private boolean tieneAireAcondicionado;

    public Automovil(String placa, String marca, String modelo,
                     int anio, double precioPorDia,
                     int numPuertas, String tipoTransmision,
                     boolean tieneAireAcondicionado) {
        super(placa, marca, modelo, anio, precioPorDia);
        this.numPuertas = numPuertas;
        this.tipoTransmision = tipoTransmision;
        this.tieneAireAcondicionado = tieneAireAcondicionado;
    }

    @Override
    public String getInfoDetallada() {
        return String.format("""
            AUTOMÓVIL
            Marca: %s
            Modelo: %s
            Año: %d
            Placa: %s
            Puertas: %d
            Transmisión: %s
            Aire Acondicionado: %s
            Precio/día: $%.2f
            Estado: %s
            """, marca, modelo, anio, placa, numPuertas,
                tipoTransmision, tieneAireAcondicionado ? "Sí" : "No",
                precioPorDia, disponible ? "Disponible" : "No Disponible");
    }

    @Override
    public double calcularCostoTotal(int dias) {
        double costoBase = super.calcularCostoTotal(dias);
        if (tieneAireAcondicionado) {
            costoBase += 5.0 * dias;
        }
        return costoBase;
    }
}