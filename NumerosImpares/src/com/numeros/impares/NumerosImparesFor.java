/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.numeros.impares;

/**
 *
 * @author Mariely Florian
 */
public class NumerosImparesFor {
    // 3. Realizar un programa que imprima los números impares del 1 al 100 utilizando ciclos "for".
    public static void main(String[] args){
     
        for (int i=0; i<=100; i++){
            if (i % 2 != 0) {
            System.out.println(i);
            }
       }
    }
}
