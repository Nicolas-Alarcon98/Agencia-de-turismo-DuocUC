package model;

public class ExcursionCultural extends ServicioTuristico {
    private String lugarHistorico;

    public ExcursionCultural(String nombre, int duracionHoras, String lugarHistorico) {
        super(nombre, duracionHoras);
        this.lugarHistorico = lugarHistorico;
    }

    public String getLugarHistorico() {
        return lugarHistorico;
    }

    public void setLugarHistorico(String lugarHistorico) {
        this.lugarHistorico = lugarHistorico;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Excursión cultural: " + this);
    }
    @Override
    public String mostrarResumen() {
        return "Excursión cultural: " + toString();
    }

    @Override
    public String toString() {
        return super.toString() + " | Lugar histórico: " + lugarHistorico;
    }
}