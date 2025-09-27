/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mayor.menor;

/** @author Mariely Florian */
// 7. Realizar un programa que dado dos números, me indique cual es el mayor y cual es el menor de ambos.
public class MayorMenor {
    public static void main(String[] args){
        int numero = 26; // numero dado, se puede cambiar
        System.out.println("El numero es: " + numero);
        
        int decena = numero / 10; 
        int unidad = numero % 10;
        
        if (decena > unidad){
        System.out.println("El numero mayor es " + decena);
        System.out.println("El numero menor es " + unidad);
        }
        else if (unidad > decena){
        System.out.println("El numero mayor es " + unidad);
        System.out.println("El numero menor es " + decena);
        }
        else {
        System.out.println("Ambos numeros son iguales");
        }
    }
}
