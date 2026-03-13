# Smart Vehicle Diagnostic System (Bridge + Adapter)

Aplicación de escritorio en **Java Swing** que simula un **sistema inteligente de diagnóstico de vehículos**, usando explícitamente los patrones de diseño **Bridge** y **Adapter**.

- **Bridge**: separa la abstracción de diagnóstico (`DiagnosticRoutine` y sus subclases) de las implementaciones de hardware (`ScannerProtocol` y sus implementaciones).
- **Adapter**: integra una ECU propietaria legada (`LegacyProprietaryECU`) mediante un adaptador (`ECUAdapter`) que la hace compatible con `ScannerProtocol`.

Toda la **lógica y nombres de clases** están en inglés, mientras que **toda la interfaz gráfica y los mensajes visibles al usuario** están en **español**.

---

## Requisitos

- **Java JDK 8** o superior instalado.
- Variable de entorno `JAVA_HOME` configurada (recomendado).
- `javac` y `java` disponibles en la línea de comandos.

El proyecto no usa librerías externas: solo **JDK estándar** y **Swing**.

---

## Estructura de paquetes

```text
diagnostic/
├── scanner/
│   ├── ScannerData.java
│   ├── ScannerProtocol.java
│   ├── LegacyProprietaryECU.java
│   ├── DiagnosticCodeTranslator.java
│   ├── ECUAdapter.java
│   ├── OBD2BluetoothScanner.java
│   └── WifiOBDScanner.java
├── routine/
│   ├── DiagnosticRoutine.java
│   ├── QuickScanRoutine.java
│   └── DeepAnalysisRoutine.java
└── ui/
    └── SmartVehicleDiagnosticApp.java   (contiene el método main)
```

---

## Cómo compilar

Desde la carpeta raíz del proyecto (donde está este `README.md`), ejecutar en **PowerShell** o **CMD**:

```bash
cd /d "c:\Users\HP\Downloads\taller_adapter_bridge"
javac diagnostic\scanner\*.java diagnostic\routine\*.java diagnostic\ui\*.java
```

Esto compila todas las clases respetando la estructura de paquetes.

---

## Cómo ejecutar

Una vez compilado, ejecutar la aplicación con:

```bash
cd /d "c:\Users\HP\Downloads\taller_adapter_bridge"
java diagnostic.ui.SmartVehicleDiagnosticApp
```

Se abrirá una ventana con:

- Selección de tipo de escáner (Bluetooth, WiFi, ECU propietaria con adaptador).
- Selección de tipo de rutina (escaneo rápido o análisis profundo).
- Un área para ver el resultado del diagnóstico en **español**.

El escaneo se ejecuta en segundo plano usando `SwingWorker`, simulando tiempos reales con `Thread.sleep()` y generando lecturas de sensores con `Math.random()` para:

- Voltaje de batería.
- RPM del motor.
- Temperatura del refrigerante.

También se simulan códigos de avería OBD-II en formato hexadecimal que se traducen a descripciones en español.

---

## Notas sobre los patrones de diseño

- **Bridge**
  - Abstracción: `DiagnosticRoutine` (y sus subclases `QuickScanRoutine`, `DeepAnalysisRoutine`).
  - Implementación: `ScannerProtocol` y concretas `OBD2BluetoothScanner`, `WifiOBDScanner`, `ECUAdapter`.
  - Permite cambiar el tipo de rutina o el tipo de escáner sin modificar el otro lado.

- **Adapter**
  - Sistema legado: `LegacyProprietaryECU`, con métodos incompatibles (`fetchRawHexData`, `pingLegacyPin`, etc.).
  - Adaptador: `ECUAdapter` implementa `ScannerProtocol` y traduce las llamadas estándar al API legado.

---

## Ejecución rápida (resumen)

```bash
cd /d "c:\Users\HP\Downloads\taller_adapter_bridge"
javac diagnostic\scanner\*.java diagnostic\routine\*.java diagnostic\ui\*.java
java diagnostic.ui.SmartVehicleDiagnosticApp
```

