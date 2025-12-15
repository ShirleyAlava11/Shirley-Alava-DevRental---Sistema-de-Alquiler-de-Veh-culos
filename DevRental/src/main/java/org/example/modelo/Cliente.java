package org.example.modelo;

public class Cliente {
    private String cedula;
    private String nombre;
    private String telefono;
    private String email;
    private String licenciaConducir;

    public Cliente(String cedula, String nombre, String telefono,
                   String email, String licenciaConducir) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.telefono = telefono;
        this.email = email;
        this.licenciaConducir = licenciaConducir;
    }

    // Getters
    public String getCedula() { return cedula; }
    public String getNombre() { return nombre; }
    public String getTelefono() { return telefono; }
    public String getEmail() { return email; }
    public String getLicenciaConducir() { return licenciaConducir; }

    @Override
    public String toString() {
        return String.format("%s (Cédula: %s, Tel: %s)",
                nombre, cedula, telefono);
    }
}