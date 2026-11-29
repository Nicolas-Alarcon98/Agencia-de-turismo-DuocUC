package data;

import model.ExcursionCultural;
import model.PaseoLacustre;
import model.RutaGastronomica;
import model.ServicioTuristico;

public class GestorServicios {
    public ServicioTuristico[] crearServiciosDePrueba() {
        return new ServicioTuristico[]{
                new RutaGastronomica("Sabores de Llanquihue", 3, 4),
                new RutaGastronomica("Cocina del Lago", 2, 3),
                new PaseoLacustre("Navegación por el lago", 2, "Catamarán"),
                new PaseoLacustre("Atardecer en el lago", 1, "Lancha"),
                new ExcursionCultural("Historia de Frutillar", 3, "Teatro del Lago"),
                new ExcursionCultural("Patrimonio de Puerto Varas", 2, "Iglesia del Sagrado Corazón")
        };
    }
}