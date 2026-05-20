package com.techlab.articulo.model;
import java.util.ArrayList;

public class MostrarArticulos {
    public static void mostrarArticulos(ArrayList<Articulo> articulos, int rubro){

        //Hago un switch para cuando haya muchos rubros, por ahora
        // rubro 1 es electro, y 2 comida
        switch(rubro){
            case 1: System.out.println("Eligió Electrónicos");
                    for(Articulo articuloTemp : articulos){
                            if(articuloTemp instanceof ArticuloElectronico){
                                //
                                System.out.println(articuloTemp.toString());
                            }
                        }
                    //Aclaro de nuevo para ayuda visual del operario    
                    System.out.println( "(Electrónicos)");
            break;
            case 2:System.out.println("Eligió Alimenticios"); 
                for(Articulo articuloTemp : articulos){
                        if(articuloTemp instanceof ArticuloAlimenticio){
                            System.out.println(articuloTemp.toString());
                        }
                    }
                    //Aclaro de nuevo para ayuda visual del operario
                    System.out.println( "(Alimenticios)");
            ;
            break;
            default:;
        }

    }
}
