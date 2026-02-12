/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.ejerciciopropueston14;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Ejerciciopropueston14 {

    public static void main(String[] args) {
            
    Scanner scanner = new Scanner(System.in);
    
    System.out.println("Ingresa un numero: ");
    double numero = scanner.nextDouble();
    
    double cuadrado = Calculos.calcular_cuadrado(numero);
    double cubo = Calculos.calcular_cubo(numero);
    
    System.out.println("El valor del cuadrado es: " + cuadrado);
    System.out.println("El valor del cubo es: " + cubo);
    }
}
