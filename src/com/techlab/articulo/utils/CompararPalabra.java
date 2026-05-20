package com.techlab.articulo.utils;
import java.util.ArrayList;
//hacer que use también array de strings con sobrecarga.
import java.util.Arrays;

//Dejo dos métodos; uno para Array y otro para ArraList.
//con sobrecarga para usar con mensaje


public class CompararPalabra {
    public static boolean comparaPablabraArrayList(ArrayList<String> palabras, String palabra){
        boolean esIgual = false;
        for(String palabraTemp : palabras ){
            if(palabra.contains(palabraTemp.trim())){
                esIgual = true;
            }
        }   
        // for(String palabraTemp : palabras ){
        //     if(palabraTemp.trim().equalsIgnoreCase(palabra)){
        //         esIgual = true;
        //     }
        // }
        return esIgual;
    }
        public static boolean comparaPablabraArray(String[] palabras, String palabra){
            boolean esIgual = false;
        for(String palabraTemp : palabras ){
            if(palabra.contains(palabraTemp.trim())){
                esIgual = true;
            }
        }   
        // for(String palabraTemp : palabras ){
        //     if(palabraTemp.trim().equalsIgnoreCase(palabra)){
        //         esIgual = true;
        //     }
        // }
        return esIgual;
    }
    //con sobrecarga para usar con mensaje
        public static boolean comparaPablabraArrayList(ArrayList<String> palabras, String palabra, String mensaje){
        boolean esIgual = false;
        for(String palabraTemp : palabras ){
            if(palabra.contains(palabraTemp.trim())){
                esIgual = true;
            }
        }        
        // for(String palabraTemp : palabras ){
        //     if(palabraTemp.trim().equalsIgnoreCase(palabra)){
        //         esIgual = true;
        //     }
        // }
        System.out.println(mensaje);
        return esIgual;
    }
        public static boolean comparaPablabraArray(String[] palabras, String palabra, String mensaje){
    
    //con sobrecarga para usar con mensaje
            boolean esIgual = false;
        for(String palabraTemp : palabras ){
            if(palabra.contains(palabraTemp.trim())){
                esIgual = true;
            }
        } 
        // for(String palabraTemp : palabras ){
        //     if(palabraTemp.trim().equalsIgnoreCase(palabra)){
        //         esIgual = true;
        //     }
        // }
        System.out.println(mensaje);
        return esIgual;
    }
}
