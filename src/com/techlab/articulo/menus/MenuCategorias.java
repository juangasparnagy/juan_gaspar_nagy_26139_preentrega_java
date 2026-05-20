package com.techlab.articulo.menus;
import java.util.ArrayList;
import java.util.Scanner;

import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.model.PideEntero;

public class MenuCategorias extends Menu{
    private Scanner scanner;
    private String nombre;
    private ArrayList<Categoria> categorias;

    public MenuCategorias(Scanner scanner, String nombre, ArrayList<Categoria> categorias){
        //clase ABSTRACTA padre aporta los datos de creación con su constructor
        super(scanner, nombre);
        //clase hija los necesarios para continuar
        this.categorias = categorias;
    }

    public void ejecutarMenuCategorias(Scanner scanner, ArrayList<Categoria> categorias){
         System.out.println("MENÚ DE CATEGORÁS");
        int opcion;
        boolean seguir = true;
        String msg = "Ud. Ingresó un caracter que no es un número\n Ingrese un número de opción válida";
        do{
            System.out.println("1 - CREAR CATEGORIA");
            System.out.println("2 - LISTAR TODAS LAS CATEGORÍAS");
            System.out.println("3 - MODIFICAR UNA CATEGORÍA");
            System.out.println("4 - ELIMINAR UN CATEGORÍA");
            System.out.println("5 - VOLVER AL MENÚ ANTERIOR");
            
            
            opcion = PideEntero.pideInt(scanner, msg);

            switch(opcion){
                case 1: crearCategoria(scanner, categorias);
                //Imp("CREAR ARTICULO");           
                break;
                case 2:System.out.println("LISTANDO TODAS LAS CATEGORÍAS");
                        mostrarCategorias(categorias);

                        //Falta hacer que muestre los articulos       
                //mostrarArrayArticulosElectronicos(articulos);
                break;
                
                case 3:System.out.println("MODIFICAR UN ARTICULO");
                break;
                case 4:System.out.println("ELIMINAR UN ARTICULO");
                break;
                case 5: System.out.println("5 - VOLVER AL MENÚ ANTERIOR");
                        seguir = false;
                        //System.out.println("Seguir es: "+seguir);
                break;
                default:
                        //Esto desde mi punto de vista funciona como un control de errores
                        //porque pide exactitud y el while se encarga de seguir pidiendo en caso
                        //  de poner algo que no sea el número de opción válida.
                        System.out.println("Ingrese una opción válida");
                      
            }
        }while(seguir == true);
    }
    public void mostrarCategorias(ArrayList<Categoria> categorias){
            for(Categoria categoriaTemp : categorias){
            System.out.println("código: " + categoriaTemp.getCodigo()
            + ", " + categoriaTemp.getNombre() 
            + ", " + categoriaTemp.getDescripcion());
        }
    }
    //por el momento solo muestra, recordar que tiene que manejar
    // el arraylist del main

    public void crearCategoria(Scanner scanner, ArrayList<Categoria> categorias){
            System.out.println("por el momento sólo muestra falta que cree");
            for(Categoria categoriaTemp : categorias){
            System.out.println("código: " + categoriaTemp.getCodigo()
            + ", " + categoriaTemp.getNombre() 
            + ", " + categoriaTemp.getDescripcion());
        }
        System.out.println("por el momento sólo muestra falta que cree");
    }
}
