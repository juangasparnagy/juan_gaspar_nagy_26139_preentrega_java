package com.techlab.articulo.utils;

import java.util.ArrayList;

import com.techlab.articulo.model.Articulo;


public class ValidaArticuloCodigo {
    public static boolean validarArticuloCodigo(ArrayList<Articulo> articulos, int codigo){
        
        for( Articulo articulo : articulos){
            if( articulo.getCodigo() == codigo)
            // si son iguales no es válido el código porque es repetido.
                {System.out.println("código de artículo repetido, ya existe");
                    return false;}
          }
          // si son distintos sí es válido, y no hay tercer posibilidad.
          return true;
        }
    }
 

