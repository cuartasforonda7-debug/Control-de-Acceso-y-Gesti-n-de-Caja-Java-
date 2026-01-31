# 🛡️ Sistema de Control de Acceso y Gestión de Flujo (Portero Java)

Este proyecto es una simulación lógica de un sistema de control de acceso para establecimientos. El programa gestiona el ingreso de usuarios basándose en criterios de edad, estatus de membresía (VIP) y realiza una auditoría financiera en tiempo real.

---

## 🚀 Funcionalidades Principales

- **Validación Multicapa:** Comprobación de mayoría de edad y jerarquía de acceso (VIP vs. General).
- **Ciclo de Atención Continua:** Implementación de bucles `while` para procesar múltiples clientes sin reiniciar la aplicación.
- **Gestión de Caja:** Sistema de acumulación de ingresos para reporte de ventas totalizado.
- **Control de Rechazos:** Contador de usuarios no permitidos para análisis de tráfico.
- **Limpieza de Buffer:** Manejo profesional de la clase `Scanner` para evitar errores de entrada de datos en consola.

---

## 🛠️ Tecnologías Utilizadas

- **Lenguaje:** Java 17+
- **Herramientas de Desarrollo:** Visual Studio Code
- **Conceptos Aplicados:** - Estructuras de control condicional (`if-else` anidados).
  - Estructuras de repetición (`while` loops).
  - Manejo de recursos (`Scanner` con cierre preventivo).
  - Tipos de datos primitivos y envoltorios (`double`, `int`, `boolean`, `String`).

---

## 📋 Estructura de la Lógica

El algoritmo se divide en los siguientes bloques técnicos:

1. **Inicialización:** Declaración de acumuladores (caja) y contadores (rechazos).
2. **Ciclo Principal:** Mantiene el sistema activo mientras la condición "discotecaAbierta" sea verdadera.
3. **Captura de Datos:** Interacción con el usuario mediante consola.
4. **Capa de Decisión:** Validación de reglas de negocio (Edad -> VIP -> Cobro).
5. **Cierre y Auditoría:** Impresión de estados finales y liberación de memoria.



---

## 💻 Cómo Ejecutar el Proyecto

1. Clona este repositorio o descarga el archivo `Portero.java`.
2. Asegúrate de tener instalado el **JDK** (Java Development Kit).
3. Abre una terminal en la carpeta del archivo.
4. Compila el programa:
   ```bash
   javac Portero.java
