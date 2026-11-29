![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Actividad Formativa S6 – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto

- **Nombre completo:** Nicolas Alarcón
- **Sección:**
- **Carrera:** Analista programador
- **Sede:** Online

---

## 📘 Descripción general del sistema

Este proyecto corresponde a la actividad de la Semana 6 de la asignatura _Desarrollo Orientado a Objetos I_. En el caso de **Llanquihue Tour**, se modelan servicios turísticos mediante una jerarquía de clases: una superclase contiene los datos comunes y tres subclases agregan información propia.

## 🧱 Estructura general del proyecto

```plaintext
📁 LlanquihueTourApp/
└── src/
    ├── model/          # ServicioTuristico y sus subclases
    ├── data/           # Creación de servicios de ejemplo
    └── ui/             # Main de la actividad S6
```

El proyecto conserva además las clases y paquetes de actividades anteriores (`app`, `service` y `util`).

### Clases implementadas para S6

| Clase | Paquete | Descripción |
| ----- | ------- | ----------- |
| `ServicioTuristico` | `model` | Superclase con nombre y duración en horas. |
| `RutaGastronomica` | `model` | Hereda el servicio y agrega el número de paradas. |
| `PaseoLacustre` | `model` | Hereda el servicio y agrega el tipo de embarcación. |
| `ExcursionCultural` | `model` | Hereda el servicio y agrega un lugar histórico. |
| `GestorServicios` | `data` | Crea dos ejemplos de cada subclase. |
| `Main` | `ui` | Muestra los servicios de ejemplo por consola. |

## ⚙️ Instrucciones para ejecutar el proyecto

1. Abre `LlanquihueTourApp` en IntelliJ IDEA.
2. Verifica que el proyecto utilice JDK 17 o superior.
3. Abre `src/ui/Main.java` y ejecuta su método `main` con el ícono verde. También puedes seleccionar `ui.Main` en la configuración de ejecución.
4. Revisa la salida en la consola de IntelliJ.

El archivo `src/app/Main.java` es el punto de entrada de una actividad anterior. Para ejecutar S6, selecciona `ui.Main`.

### Salida esperada

```text
=== SERVICIOS DE LLANQUIHUE TOUR ===
Servicio: Sabores de Llanquihue | Duración: 3 horas | Número de paradas: 4
Servicio: Cocina del Lago | Duración: 2 horas | Número de paradas: 3
Servicio: Navegación por el lago | Duración: 2 horas | Embarcación: Catamarán
Servicio: Atardecer en el lago | Duración: 1 hora | Embarcación: Lancha
Servicio: Historia de Frutillar | Duración: 3 horas | Lugar histórico: Teatro del Lago
Servicio: Patrimonio de Puerto Varas | Duración: 2 horas | Lugar histórico: Iglesia del Sagrado Corazón
```

---

**Repositorio GitHub:** LlanquihueTourApp  
**Fecha de entrega:** [Pendiente]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Formativa S6
