package com.techlab.articulo.model;
import java.util.Scanner;

// Esta clase no se instancia, sólo usa métodos de clase static.
public class TextoNoVacio {
    public static String leerTextoNoVacio(Scanner scanner, String mensaje){
        while(true){
            System.out.println(mensaje);
            String texto = scanner.nextLine();
            if(!texto.trim().isEmpty()){
                return texto;
            //también puede ir sin else, porque return garantiza la terminación del bucle.                
            }else{
                System.out.println("El texto ingresado estaba vacío, debe ingresar texto válido.");
            }
        }
        
    }
}
