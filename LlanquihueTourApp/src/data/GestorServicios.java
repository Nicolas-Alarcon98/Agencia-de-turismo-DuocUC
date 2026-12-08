package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

import java.util.ArrayList;
import java.util.List;

public class GestorServicios {
    public List<ServicioTuristico> crearServiciosDePrueba() {
        List<ServicioTuristico> servicios = new ArrayList<>();
        servicios.add(new RutaGastronomica("Sabores de Llanquihue", 3, 4));
        servicios.add(new RutaGastronomica("Cocina del Lago", 2, 3));
        servicios.add(new PaseoLacustre("Navegación por el lago", 2, "Catamarán"));
        servicios.add(new PaseoLacustre("Atardecer en el lago", 1, "Lancha"));
        servicios.add(new ExcursionCultural("Historia de Frutillar", 3, "Teatro del Lago"));
        servicios.add(new ExcursionCultural("Patrimonio de Puerto Varas", 2, "Iglesia del Sagrado Corazón"));
        return servicios;
    }
}