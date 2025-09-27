/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.par.impar;
/** @author Mariely Florian */
// 8. Realizar un programa que ingresado un numero, me indique si es par o impar.
public class ParImpar {
    public static void main(String[] args){
       int numImpar = 3; // numero dado, se puede cambiar
       int numPar = 2;
       
        System.out.println("Los numeros son: " + numImpar + " y " + numPar);
        
        if (numImpar % 2 != 0)
        { 
            System.out.println("El numero " + numImpar + " es impar");
            System.out.println("El numero " + numPar + " es par");
        }
    }
}
