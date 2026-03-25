# Sauce Demo Automation - Playwright & Cucumber (Java)

Proyecto de automatización de pruebas para la plataforma Sauce Demo utilizando **Playwright** con el framework de BDD **Cucumber** en **Java**.

## 🛠️ Requisitos
*   **Java 17** o superior.
*   **Maven** instalado.
*   Conexión a internet (para descargar dependencias y el binario de Playwright).

## 🚀 Instalación y Configuración
1.  Clonar el repositorio o descargar los archivos.
2.  Importar el proyecto como un proyecto Maven en tu IDE favorito (IntelliJ, Eclipse, VS Code).
3.  Ejecutar el siguiente comando para descargar las dependencias y los navegadores de Playwright:
    ```bash
    mvn clean install
    ```

## 🧪 Ejecución de Pruebas
Existen varias formas de ejecutar los escenarios:

### Desde Maven
Para ejecutar todos los tests y generar el reporte:
```bash
mvn test
```

### Desde el IDE
Ejecutar la clase `runner.TestRunner` situada en `src/test/java/runner/`.

## 📂 Estructura del Proyecto
*   `src/test/resources/features/`: Escenarios de prueba escritos en lenguaje Gherkin (Español).
*   `src/test/java/runner/`: Punto de entrada para la ejecución de la suite.
*   `src/test/java/pasos/`: Implementación de los pasos (Step Definitions).
*   `src/test/java/hooks/`: Gestión del ciclo de vida del navegador (Setup y Teardown).
*   `src/test/java/paginas/`: Clases Page Object que encapsulan la lógica de interacción con la web.
*   `src/test/java/selectores/`: Clase centralizada de locadores para facilitar el mantenimiento.

## 📊 Estrategia de Automatización
*   **Patrón Page Object Model (POM):** Garantiza que los cambios en la UI solo afecten a un lugar específico, mejorando la mantenibilidad.
*   **Separación de Selectores:** Se utilizan clases separadas para locadores, evitando "Hard Coding" de selectores en la lógica de negocio.
*   **Aislamiento de Navegador:** Se utiliza un contexto limpio por cada escenario para evitar fugas de estado entre pruebas.
*   **Reportes:** Cucumber genera reportes en formato HTML en la carpeta `target/cucumber-reports/`.

---
*QA Challenge - Automatización Saucedemo*
