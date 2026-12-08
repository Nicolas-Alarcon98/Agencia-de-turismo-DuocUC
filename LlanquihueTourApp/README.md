![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Actividad Formativa S7 – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto

- **Nombre completo:** Nicolas Alarcón
- **Sección:**
- **Carrera:** Analista programador
- **Sede:** Online

---

## 📘 Descripción general del sistema

Esta semana se amplía el sistema de **Llanquihue Tour** para reunir distintos tipos de servicios turísticos en una colección `List<ServicioTuristico>`. Cada subclase sobrescribe `mostrarInformacion()` para mostrar sus datos específicos cuando se recorre la lista mediante referencias de tipo `ServicioTuristico`.

## 🧱 Estructura general del proyecto

```plaintext
📁 LlanquihueTourApp/
└── src/
    ├── model/          # Jerarquía de servicios turísticos y modelos anteriores
    ├── data/           # Gestor de servicios turísticos
    ├── ui/             # Main de la actividad S7
    ├── app/            # Main de la actividad anterior
    ├── service/        # Gestor y lector de personas
    └── util/            # Validaciones
```

### Clases implementadas para S7

| Clase | Paquete | Descripción |
| ----- | ------- | ----------- |
| `ServicioTuristico` | `model` | Superclase con un método base `mostrarInformacion()`. |
| `RutaGastronomica` | `model` | Sobrescribe el método y muestra sus paradas. |
| `PaseoLacustre` | `model` | Sobrescribe el método y muestra su embarcación. |
| `ExcursionCultural` | `model` | Sobrescribe el método y muestra el lugar histórico. |
| `GestorServicios` | `data` | Crea seis servicios y los devuelve en una `List<ServicioTuristico>`. |
| `Main` | `ui` | Recorre la lista e invoca `mostrarInformacion()` polimórficamente. |

## ⚙️ Instrucciones para compilar y ejecutar

1. Abre `LlanquihueTourApp` en IntelliJ IDEA y verifica que utilice JDK 17 o superior.
2. Desde la terminal, ubícate en la carpeta raíz del proyecto y compila:

   ```bash
   javac -encoding UTF-8 -d out -sourcepath src src/ui/Main.java
   ```

3. Ejecuta la actividad S7:

   ```bash
   java -cp out ui.Main
   ```

También puedes abrir `src/ui/Main.java` y ejecutar su método `main` con el ícono verde. `src/app/Main.java` corresponde a la actividad anterior.

### Salida esperada

```text
=== SERVICIOS DE LLANQUIHUE TOUR ===
Ruta gastronómica: Servicio: Sabores de Llanquihue | Duración: 3 horas | Número de paradas: 4
Ruta gastronómica: Servicio: Cocina del Lago | Duración: 2 horas | Número de paradas: 3
Paseo lacustre: Servicio: Navegación por el lago | Duración: 2 horas | Embarcación: Catamarán
Paseo lacustre: Servicio: Atardecer en el lago | Duración: 1 hora | Embarcación: Lancha
Excursión cultural: Servicio: Historia de Frutillar | Duración: 3 horas | Lugar histórico: Teatro del Lago
Excursión cultural: Servicio: Patrimonio de Puerto Varas | Duración: 2 horas | Lugar histórico: Iglesia del Sagrado Corazón
```

---

**Repositorio GitHub:** LlanquihueTourApp  
**Fecha de entrega:** [Pendiente]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Formativa S7