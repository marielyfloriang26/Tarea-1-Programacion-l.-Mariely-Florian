/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tabla.multiplicacion;
/**
 *
 * @author Mariely Florian
 */
public class TablaMultiplicacion {
    //6. Realizar un programa que mediante la utilización de bucles, debe permitir imprimir cualquier tabla de multiplicar.
    public static void main(String[] args){ 
        int num = 8;// numero de la tabla a imprimir
        System.out.println("Tabla de multiplicar del " + num);   
        
        for (int i=1; i<=10; i++)
        {
            System.out.println(num + " x " + i + " = " + (num * i));
        }
    }
}
