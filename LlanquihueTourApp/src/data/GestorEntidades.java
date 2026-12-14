package data;

import model.ColaboradorExterno;
import model.Direccion;
import model.ExcursionCultural;
import model.GuiaTuristico;
import model.PaseoLacustre;
import model.Registrable;
import model.RutaGastronomica;
import model.ServicioTuristico;
import model.Vehiculo;

import java.util.ArrayList;

public class GestorEntidades {
    private final ArrayList<Registrable> entidades = new ArrayList<>();

    public GestorEntidades() {
        Direccion direccion = new Direccion("Av. Costanera", "480", "Puerto Varas", "Los Lagos");
        agregar(new GuiaTuristico("15432109-K", "Pedro Muñoz", "+56 9 2345 6789",
                direccion, "Guía turístico", 850000, "Inglés", "Rutas lacustres"));
        agregar(new Vehiculo("ABCD12", "Van Hyundai", 2022));
        agregar(new ColaboradorExterno("Ana Navarro", "Navegaciones del Lago", "Paseos en lancha"));
        agregar(new RutaGastronomica("Sabores de Llanquihue", 3, 4));
        agregar(new PaseoLacustre("Atardecer en el lago", 1, "Catamarán"));
        agregar(new ExcursionCultural("Historia de Frutillar", 3, "Teatro del Lago"));
    }

    public void agregar(Registrable entidad) {
        if (entidad == null) {
            throw new IllegalArgumentException("La entidad no puede estar vacía.");
        }

        if (entidad instanceof GuiaTuristico guiaNuevo) {
            for (Registrable existente : entidades) {
                if (existente instanceof GuiaTuristico guia
                        && guia.getRut().equalsIgnoreCase(guiaNuevo.getRut())) {
                    throw new IllegalArgumentException("Ya existe un guía con ese RUT.");
                }
            }
        } else if (entidad instanceof Vehiculo vehiculoNuevo) {
            for (Registrable existente : entidades) {
                if (existente instanceof Vehiculo vehiculo
                        && vehiculo.getPatente().equalsIgnoreCase(vehiculoNuevo.getPatente())) {
                    throw new IllegalArgumentException("Ya existe un vehículo con esa patente.");
                }
            }
        } else if (entidad instanceof ColaboradorExterno colaboradorNuevo) {
            for (Registrable existente : entidades) {
                if (existente instanceof ColaboradorExterno colaborador
                        && colaborador.getNombre().equalsIgnoreCase(colaboradorNuevo.getNombre())
                        && colaborador.getEmpresa().equalsIgnoreCase(colaboradorNuevo.getEmpresa())) {
                    throw new IllegalArgumentException("Ese colaborador ya está registrado para la empresa.");
                }
            }
        }

        entidades.add(entidad);
    }

    public String mostrarResumen() {
        if (entidades.isEmpty()) {
            return "No hay entidades registradas.";
        }

        StringBuilder resumen = new StringBuilder();
        for (Registrable entidad : entidades) {
            resumen.append(entidad.mostrarResumen()).append("\n\n");
        }
        return resumen.toString();
    }
}