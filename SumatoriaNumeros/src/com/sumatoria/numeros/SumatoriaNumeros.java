/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sumatoria.numeros;

/**
 *
 * @author Mariely Florian
 */
// 5. Realizar un programa que imprima la sumatoria de los números del 1 al 50 utilizando ciclos "do while".
public class SumatoriaNumeros {
    public static void main(String[] args){
        int i = 1;
        int suma = 0;
        do {
        suma+=i;
        i++;
        
        } while (i <= 50);
        System.out.println("La suma de 1 hasta 50 es de: " + suma);
    }
}
