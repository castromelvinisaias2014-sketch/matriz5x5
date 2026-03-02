/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.matriz5x5;
import java.util.Scanner;
/**
 *
 * @author Melvin
 */
public class Matriz5x5 {

    /**
     * @param args
     */
    

    /**
     *
     * @param args */
   
    
    public static void main(String[] args) {
    
        try (Scanner sc = new Scanner(System.in)) {
            int[][] matriz = new int[5][5];
            
            System.out.println("Ingrese los valores para la matriz 5x5:");
            
            // Ingreso de datos
            for (int fila = 0; fila < 5; fila++) {
                for (int columna = 0; columna < 5; columna++) {
                    System.out.print("Ingrese el valor para la posición [" + fila + "][" + columna + "]: ");
                    matriz[fila][columna] = sc.nextInt();
                }
            }
            
            
            System.out.println("\nMatriz ingresada:\n");
            
            for (int fila = 0; fila < 5; fila++) {
                for (int columna = 0; columna < 5; columna++) {
                    System.out.print(matriz[fila][columna] + "\t");
                }
                System.out.println(); 
            }
        }
    }
}
    
    

