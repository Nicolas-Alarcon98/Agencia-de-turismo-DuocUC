package model;

import util.Validador;

public class Vehiculo implements Registrable {
    private String patente;
    private String modelo;
    private int anio;

    public Vehiculo(String patente, String modelo, int anio) {
        setPatente(patente);
        setModelo(modelo);
        setAnio(anio);
    }

    public String getPatente() {
        return patente;
    }

    public void setPatente(String patente) {
        this.patente = Validador.texto(patente, "patente");
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = Validador.texto(modelo, "modelo");
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        if (anio < 1900) {
            throw new IllegalArgumentException("El año del vehículo no es válido.");
        }
        this.anio = anio;
    }

    @Override
    public String mostrarResumen() {
        return "Vehículo: " + toString();
    }

    @Override
    public String toString() {
        return "Patente: " + patente + " | Modelo: " + modelo + " | Año: " + anio;
    }
}