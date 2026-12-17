/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package CODE_REGISTROVENTAS;

import javax.swing.JOptionPane;

/**
 *
 * @author Victor Daniel
 */
public class Registro_Ventas {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       
    double[] ventas = new double[7];
    
        String[] dias = {"Lunes", "Martes", "Miércoles", "Jueves", "Viernes", "Sábado", "Domingo"};

        // Ingreso de ventas
        for (int i = 0; i < ventas.length; i++) {
            ventas[i] = Double.parseDouble(JOptionPane.showInputDialog("Ingrese ventas del " + dias[i] + ":"));
        }

        double suma = 0;
        double mayor = ventas[0], menor = ventas[0];
        int diaMayor = 0, diaMenor = 0;

        for (int i = 0; i < ventas.length; i++) {
            suma += ventas[i];
            if (ventas[i] > mayor) {
                mayor = ventas[i];
                diaMayor = i;
            }
            if (ventas[i] < menor) {
                menor = ventas[i];
                diaMenor = i;
            }
        }

        double promedio = suma / ventas.length;

        // Mostrar resultados
        String reporte = "REPORTE SEMANAL DE VENTAS\n"
                + "" +
                         "\nTotal ventas semanal: $" + String.format("%.2f", suma) + " pesos"+
                         "\nPromedio diario: $" + String.format("%.2f", promedio) +" pesos"+
                         "\nDía con mayor venta: " + dias[diaMayor] + " $" + mayor + "" +" pesos"+
                         "\nDía con menor venta: " + dias[diaMenor] + " $" + menor + "" +" pesos"+
                
                         "\n\nListado de ventas por día:\n";

        for (int i = 0; i < ventas.length; i++) {
            reporte += dias[i] + ": $" + ventas[i] +" pesos"+ "\n";
        }

        JOptionPane.showMessageDialog(null, reporte);
    }
    
    }
    

