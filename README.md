![Duoc UC](https://www.duoc.cl/wp-content/uploads/2022/09/logo-0.png)

# 🧠 Actividad Sumativa S8 – Desarrollo Orientado a Objetos I

## 👤 Autor del proyecto

- **Nombre completo:** Nicolas Alarcón
- **Sección:**
- **Carrera:** Analista programador
- **Sede:** Online

---

## 📘 Descripción general del sistema

Esta versión de **Llanquihue Tour** integra la interfaz `Registrable`, una colección polimórfica de entidades y una interfaz gráfica sencilla. Desde la ventana se pueden agregar guías turísticos y vehículos y consultar el resumen de las entidades registradas.

## 🧱 Estructura general del proyecto

```plaintext
📁 LlanquihueTourApp/
└── src/
    ├── model/          # Interfaz y modelos del sistema
    ├── data/           # Gestores de entidades y servicios
    └── ui/             # Ventana gráfica y Main
```

### Clases e interfaz utilizadas

| Clase o interfaz | Paquete | Descripción |
| ---------------- | ------- | ----------- |
| `Registrable` | `model` | Define el método `mostrarResumen()`. |
| `Persona` y sus subclases | `model` | Mantienen la jerarquía existente y generan resúmenes. |
| `Vehiculo` | `model` | Entidad con patente, modelo y año. |
| `ColaboradorExterno` | `model` | Entidad con nombre, empresa y servicio. |
| `ServicioTuristico` y subclases | `model` | Servicios turísticos integrados a `Registrable`. |
| `GestorEntidades` | `data` | Guarda entidades en un `ArrayList<Registrable>` y usa `instanceof` para evitar RUT de guías, patentes de vehículos y colaboradores duplicados. |
| `VentanaEntidades` | `ui` | Formulario simple para agregar guías y vehículos y ver registros. |
| `Main` | `ui` | Inicia la ventana gráfica. |

## ⚙️ Instrucciones para compilar y ejecutar

1. Abre `LlanquihueTourApp` en IntelliJ IDEA y verifica que utilice JDK 17 o superior.
2. Ejecuta `src/ui/Main.java` con el ícono verde. Asegúrate de seleccionar `ui.Main`, no `app.Main`.

Desde PowerShell, ubicado en la raíz del proyecto, también puedes ejecutar:

```powershell
$archivos = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $archivos
java -cp out ui.Main
```

La ventana permite ingresar una guía o un vehículo; la lista de resúmenes se actualiza automáticamente.


---

**Repositorio GitHub:** [Agencia-de-turismo-DuocUC](https://github.com/Nicolas-Alarcon98/Agencia-de-turismo-DuocUC)
**Fecha de entrega:** [Pendiente]

---

© Duoc UC | Escuela de Informática y Telecomunicaciones | Actividad Sumativa S8

