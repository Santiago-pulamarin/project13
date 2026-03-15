/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.mavenproject13;

/**
 *
 * @author USER
 */
public class Mavenproject13 {

    // Método que recibe dos parámetros y retorna el área
    public static double calcularArea(double base, double altura) {
        double area = base * altura;
        return area;
    }

    public static void main(String[] args) {

        double base = 5;
        double altura = 3;

        double resultado = calcularArea(base, altura);

        System.out.println("El área del rectángulo es: " + resultado);
    }
}
