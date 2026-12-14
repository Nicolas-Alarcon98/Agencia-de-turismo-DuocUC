package model;

public class RutaGastronomica extends ServicioTuristico {
    private int numeroDeParadas;

    public RutaGastronomica(String nombre, int duracionHoras, int numeroDeParadas) {
        super(nombre, duracionHoras);
        this.numeroDeParadas = numeroDeParadas;
    }

    public int getNumeroDeParadas() {
        return numeroDeParadas;
    }

    public void setNumeroDeParadas(int numeroDeParadas) {
        this.numeroDeParadas = numeroDeParadas;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Ruta gastronómica: " + this);
    }
    @Override
    public String mostrarResumen() {
        return "Ruta gastronómica: " + toString();
    }

    @Override
    public String toString() {
        return super.toString() + " | Número de paradas: " + numeroDeParadas;
    }
}