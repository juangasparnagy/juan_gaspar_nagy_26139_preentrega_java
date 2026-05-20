package com.techlab.articulo.menus;
import java.util.ArrayList;
import java.util.Scanner;

import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.model.CrearArticulo;
import com.techlab.articulo.model.MostrarArticulos;
import com.techlab.articulo.model.PideEntero;


public class MenuArticulos extends Menu {
    private Scanner scanner;
    private String nombre;
    private ArrayList<Articulo> articulos;
    private ArrayList<Categoria> categorias;

        public MenuArticulos(Scanner scanner, String nombre, ArrayList<Articulo> articulos, ArrayList<Categoria> categorias){
        //clase ABSTRACTA padre aporta los datos de creación con su constructor
        super(scanner, nombre);
        //clase hija los necesarios para continuar
        this.articulos = articulos;
        this.categorias = categorias;
    }

        public void ejecutarMenuArticulo(Scanner scanner, ArrayList<Articulo> articulos, ArrayList<Categoria> categorias){
        System.out.println("MENÚ DE ARTÍCULOS");
        int opcion;
        boolean seguir = true;
        String msg = "Ud. Ingresó un caracter que no es un número\n Ingrese un número de opción válida";
        do{
            System.out.println("1 - CREAR ARTICULO");
            System.out.println("2 - LISTAR TODOS LOS ARTICULOS");
            System.out.println("3 - MODIFICAR UN ARTICULO");
            System.out.println("4 - ELIMINAR UN ARTICULO");
            System.out.println("5 - VOLVER AL MENÚ ANTERIOR");
            
            
            opcion = PideEntero.pideInt(scanner, msg);

            switch(opcion){
                case 1: menuCrearArticulos(scanner, articulos, categorias);
                //Imp("CREAR ARTICULO");           
                break;
                case 2:System.out.println("LISTANDO TODOS LOS ARTICULOS");
                        menuMostrarArticulos(scanner, articulos);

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

        //OJO, esto es un método de clase, no lleva constructor, no necesita nombre
        public void menuCrearArticulos(Scanner scanner, ArrayList<Articulo> articulos, ArrayList<Categoria> categorias){
             System.out.println("MENÚ DE ARTÍCULOS");
        int opcion;
        boolean seguir = true;
        String msg = "Ud. Ingresó un caracter que no es un número\n Ingrese un número de opción válida";
        do{
            System.out.println("1 - CREAR ARTÍCULO ELECTRÓNICO");
            System.out.println("2 - CREAR ARTÍCULO ALIMENTICIO");
            System.out.println("5 - VOLVER AL MENÚ ANTERIOR");
            opcion = PideEntero.pideInt(scanner, msg);

            switch(opcion){
                case 1: CrearArticulo.crearArticuloNew(scanner, articulos, 1, categorias);
                        //método crearArticulo(scanner, articulosElectronicos) funciona
                        //pero sólo con articulosElectronicos.
                        //probando clase CrearArticulo.crearArticulito
                    //crearArticulo(scanner, articulosElectronicos);       
                break;
                        //FALTA hacer que crearArticulo permita cargar
                        // PERO en función al tipo de artículo
                        // DE ÚLTIMA, HACER UNO PARA CADA TIPO.
                case 2:CrearArticulo.crearArticuloNew(scanner, articulos, 2, categorias);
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

        public void menuMostrarArticulos(Scanner scanner, ArrayList<Articulo> articulos){
            System.out.println("MENÚ DE MOSTRAR ARTÍCULOS");
        int opcion;
        boolean seguir = true;
        String msg = "Ud. Ingresó un caracter que no es un número\n Ingrese un número de opción válida";
        do{
            System.out.println("1 - MOSTRAR ARTÍCULOS ELECTRÓNICOS");
            System.out.println("2 - MOSTRAR ARTÍCULOS ALIMENTICIOS");
            
            System.out.println("5 - VOLVER AL MENÚ ANTERIOR");
            opcion = PideEntero.pideInt(scanner, msg);

            switch(opcion){
                case 1: MostrarArticulos.mostrarArticulos(articulos, opcion);
                        //método crearArticulo(scanner, articulosElectronicos) funciona
                        //pero sólo con articulosElectronicos.
                        //probando clase CrearArticulo.crearArticulito
                    //crearArticulo(scanner, articulosElectronicos);       
                break;
                        //FALTA hacer que crearArticulo permita cargar
                        // PERO en función al tipo de artículo
                        // DE ÚLTIMA, HACER UNO PARA CADA TIPO.
                case 2:MostrarArticulos.mostrarArticulos(articulos, opcion);;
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


}
