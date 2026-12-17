# Registro y Reporte Semanal de Ventas

Aplicación desarrollada en **Java** en Apache NetBeans para registrar las ventas diarias de una semana (lunes a domingo) mediante cuadros de diálogo interactivos (`JOptionPane`) y generar un balance estadístico completo.

## Funcionalidades
- **Captura diaria:** Solicita secuencialmente el monto de ventas desde el **Lunes** hasta el **Domingo**.
- **Reporte semanal automatizado:** Procesa los 7 registros y muestra en pantalla:
  - Total acumulado de ventas de la semana.
  - Promedio diario de ventas.
  - Día con mayor venta y su monto.
  - Día con menor venta y su monto.
  - Listado detallado de las ventas por cada día de la semana.

## Tecnologías
- **Lenguaje:** Java
- **Interfaz:** `javax.swing.JOptionPane`
- **Entorno y Compilación:** Apache NetBeans (Java Ant - `build.xml`)

## Cómo ejecutar el proyecto
1. Clona este repositorio o descárgalo en formato `.zip`.
2. Abre **Apache NetBeans** (**File > Open Project**) y selecciona la carpeta del proyecto.
3. Ejecuta el programa presionando **`F6`**.
