package ui;

import data.GestorServicios;
import model.ServicioTuristico;

public class Main {
    public static void main(String[] args) {
        GestorServicios gestor = new GestorServicios();

        System.out.println("=== SERVICIOS DE LLANQUIHUE TOUR ===");
        for (ServicioTuristico servicio : gestor.crearServiciosDePrueba()) {
            servicio.mostrarInformacion();
        }
    }
}