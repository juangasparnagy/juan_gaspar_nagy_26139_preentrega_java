package com.techlab.articulo.menus;
import java.util.ArrayList;
import java.util.Scanner;

import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.model.PideEntero;

import com.techlab.articulo.menus.MenuArticulos;
import com.techlab.articulo.menus.MenuCategorias;

public class MenuGeneral extends Menu {
    private Scanner scanner;
    private String nombre;
    private ArrayList<Articulo> articulos;
    private ArrayList<Categoria> categorias;

    public MenuGeneral(Scanner scanner, String nombre, ArrayList<Articulo> articulos, ArrayList<Categoria> categorias){
        //clase ABSTRACTA padre aporta los datos de creación
        super(scanner, nombre);
        //clase hija los necesarios para continuar
        this.articulos = articulos;
        this.categorias = categorias;
    }
    
    public void ejecutarMenuGeneral(){
        boolean seguir = true;
        //tiene que instanciar objetos de MenuArticulos y MenuCategorias, o arreglarlo para que sea
        //todo métodos static sin necesidad de instanciar.
        MenuArticulos menuArticulos = new MenuArticulos(scanner, "Menú de Artículos", articulos, categorias);
        MenuCategorias menuCategorias = new MenuCategorias(scanner, "Menú de Categorias", categorias);
        //Faltaría lo mismo con menuCategorias


        do{
            System.out.println("***Sistema de alta, baja y modificación por consola***");
            System.out.println("Ideal para Emergencias en las que no funcione el sistema principal o haya conexión limitada");
            System.out.println("Seleccione una opción de la 1 a la 3(SALIR)");
            System.out.println("1 - MENÚ DE ARTÍCULOS");
            System.out.println("2 - MENÚ DE CATEGORÍAS");
            System.out.println("3 - SALIR");
            int opcion;
            String msg = "Ud. Ingresó un caracter que no es un número\n Ingrese un número de opción válida";
            opcion = PideEntero.pideInt(scanner, msg);

            switch(opcion){
                case 1: menuArticulos.ejecutarMenuArticulo(scanner, articulos, categorias);
                break;
                case 2:menuCategorias.ejecutarMenuCategorias(scanner, categorias);
                    System.out.println("MENÚ DE CATEGORÍAS");
                        //System.out.println(seguir); 
                break;
                case 3: System.out.println("3 - ELIGIÓ SALIR");
                        seguir = false;
                        //System.out.println(seguir);
                break;
                default://System.out.println(seguir);
                        System.out.println("Ingrese una opción válida");
                      
            }
              }
        while(seguir == true);
        scanner.close();
    };
}
