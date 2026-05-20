package com.techlab.articulo.model;

import java.util.Scanner;

public class PideEntero {
    public static int pideInt(Scanner scanner, String mensaje){
        
        int entero;
        while(true){
            try{
               entero = scanner.nextInt();
               scanner.nextLine();
               System.out.println("Ud ingresó: " + String.valueOf(entero));
               return entero;

             }
            catch(Exception mal){
                System.out.println(mensaje);
                scanner.next();
                }
        }
    }
} 
    

