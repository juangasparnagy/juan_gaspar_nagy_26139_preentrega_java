package com.techlab.articulo.model;

//Me dice que este import no se usa nunca, no entiendo
//import com.techlab.articulo.model.TextoNoVacio;

import java.util.Scanner;

public class PidePalabra {
    public static String pidePalabra(Scanner scanner, String mensaje){
        //mensaje es para el error
        boolean esCorrecto =  false;
        //Me dice que la variable String puede no haber sido iniciada y no me falla, por eso lo relleno.
        String palabra = "vacío";
        System.out.println("Por el momento sería: " + palabra); 
        //También podría usar (!esCorrecto) porque son booleanos en vez de (esCorrecto == false)
        while(esCorrecto == false){
            try{
                //palabra = scanner.nextLine(); <- esto funciona pero sin comprobar vacío, útil para hacer
                //otras pruebas, qudea en comentado.
                palabra = TextoNoVacio.leerTextoNoVacio(scanner, mensaje);
                
            }
            catch(Exception mal){
                System.out.println(mensaje);
                //System.out.println("palabra en mal es: "+palabra);
                scanner.next();
                //System.out.println("palabra en mal después de next es: "+palabra);
                //Recordar: método next() es requerido para limpiar el buffer del Scanner, sino, según Gemini,
                //sigue intentando leer la basura que quedó anteriormente.
            }finally{
                System.out.println("Ud ingresó: " + palabra);
            }
            esCorrecto = true;
        }
        
        return palabra;
    }
}
