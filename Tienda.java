/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.semana13;
/**
 * ESTUDIANTE: ERICK YAMBERLA
 * @author ASUS-PC
 */
public class Tienda {
    public static double calcularTotal(double precio, int cantidad) {
        double total = precio * cantidad;
        return total;
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        double precio = 10.0;
        int cantidad = 3;
        double resultado;
        resultado = calcularTotal(precio, cantidad);
        System.out.println("El total de la compra es: $" + resultado);
    }    
}
