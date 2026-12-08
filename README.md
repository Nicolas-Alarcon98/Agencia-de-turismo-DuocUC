![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)
# 🧠 Llanquihue Tour – Desarrollo Orientado a Objetos I
**Actividad actual:** Formativa Semana 7 – Aplicando polimorfismo y colecciones genéricas
## 👤 Autor del proyecto
- **Nombre completo:** Nicolas Alarcón
- **Sección:**
- **Carrera:** Analista programador
- **Sede:** Online
---
## 📘 Descripción general del sistema
El proyecto desarrolla funcionalidades para la agencia **Llanquihue Tour** a lo largo de las actividades de la asignatura. Incluye el registro y consulta de personas, además de una jerarquía de servicios turísticos que usa herencia, sobrescritura y polimorfismo.
En la Semana 7, `GestorServicios` reúne distintos servicios en una `List<ServicioTuristico>`. `ui.Main` recorre esa lista y llama a `mostrarInformacion()`, cuyo comportamiento depende del tipo real de cada servicio.
## 🧱 Estructura general del proyecto
```plaintext
📁 Agencia-de-turismo-DuocUC/
├── README.md
└── 📁 LlanquihueTourApp/
    ├── datos/              # Datos de personas para la actividad anterior
    └── src/
        ├── app/            # Main del menú de personas
        ├── data/           # GestorServicios
        ├── model/          # Personas y servicios turísticos
        ├── service/        # Gestión y lectura de personas
        ├── ui/             # Main de la actividad S7
        └── util/           # Validaciones
```
### Clases principales
| Paquete | Clase | Descripción |
| ------- | ----- | ----------- |
| `model` | `ServicioTuristico` | Superclase con nombre, duración y `mostrarInformacion()`. |
| `model` | `RutaGastronomica` | Servicio con número de paradas; sobrescribe `mostrarInformacion()`. |
| `model` | `PaseoLacustre` | Servicio con tipo de embarcación; sobrescribe `mostrarInformacion()`. |
| `model` | `ExcursionCultural` | Servicio con lugar histórico; sobrescribe `mostrarInformacion()`. |
| `data` | `GestorServicios` | Crea y devuelve una `List<ServicioTuristico>` con seis ejemplos. |
| `ui` | `Main` | Recorre la lista y muestra cada servicio de forma polimórfica. |
| `model` | `Persona`, `Cliente`, `Empleado`, `GuiaTuristico`, `Direccion` | Modelos de personas y sus relaciones de la actividad anterior. |
| `service` | `GestorPersonas`, `LectorPersonas` | Carga y consulta personas desde el archivo CSV. |
| `util` | `Validador` | Validaciones reutilizadas por los modelos y servicios. |
## ⚙️ Instrucciones para compilar y ejecutar
1. Clona el repositorio desde GitHub:
   ```bash
   git clone https://github.com/Nicolas-Alarcon98/Agencia-de-turismo-DuocUC.git
   ```
2. Abre `LlanquihueTourApp` en IntelliJ IDEA y usa JDK 17 o superior.
3. Para compilar todas las clases, abre PowerShell en la carpeta `LlanquihueTourApp` y ejecuta:
   ```powershell
   $archivos = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
   javac -encoding UTF-8 -d out $archivos
   ```
4. Ejecuta la actividad actual, Semana 7:
   ```powershell
   java -cp out ui.Main
   ```
   En IntelliJ IDEA, también puedes abrir `src/ui/Main.java` y ejecutar su método `main`.
`app.Main` sigue disponible para ejecutar el menú de gestión de personas de la actividad anterior. Para esa versión, usa `java -cp out app.Main`.
### Salida esperada para S7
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
**Repositorio GitHub:** [Agencia-de-turismo-DuocUC](https://github.com/Nicolas-Alarcon98/Agencia-de-turismo-DuocUC)
**Fecha de entrega:** [Pendiente]
---
© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Formativa S7
