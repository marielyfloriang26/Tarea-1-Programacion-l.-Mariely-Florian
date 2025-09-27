/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package numerospares;

/**
 *
 * @author Mariely Florian
 */
public class NumerosPares {

   //4. Realizar un programa que imprima los números pares del 2 al 100 utilizando ciclos "while".
   
    public static void main(String[] args) {
       int i = 2;
        while (i <= 100){
            if (i % 2 == 0) {
            System.out.println(i);
            }
             i++;
          
        }
    }
    
}
