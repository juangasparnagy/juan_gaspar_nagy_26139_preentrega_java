import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.ArticuloElectronico;
import com.techlab.articulo.model.ArticuloAlimenticio;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.model.TextoNoVacio;
import com.techlab.articulo.model.PideEntero;
import com.techlab.articulo.model.CrearArticulo;
import com.techlab.articulo.model.MostrarArticulos;

import java.util.ArrayList;
import java.util.Scanner;

//Voy dejando el path por las dudas acá para copiar y pegar más fácil al ejecutar.
/* 
Esto no está funcionando en mi windows 10
cd cursoJAVA\preentreganew\com\techlab\articulo;
java App.java
*/
/* 
Recordar para forzar el cambio en la caché, escribir un error, guardar y ejecutar para que limpie la caché.
*/

public class App {
    
    // para escribir menos. Después se reemplaza con System.out.printl cuando no se necesite más
    public static void Imp(String aImprimir){
        System.out.println(aImprimir);
    }
    // para escribir menos al usar pideInt.
    public static int pideInt(Scanner scanner, String mensaje){
        return PideEntero.pideInt(scanner, mensaje);
    }
    //funciones que se usan dentro de Main, intenté meterlas ahí y no me dejó
    //borrar cuando no se use más y se reemplase por clase
    public static void menuArticulos(Scanner scanner, ArrayList<Articulo> articulos, ArrayList<Categoria> categorias){
        Imp("MENÚ DE ARTÍCULOS");
        int opcion;
        boolean seguir = true;
        String msg = "Ud. Ingresó un caracter que no es un número\n Ingrese un número de opción válida";
        do{
            Imp("1 - CREAR ARTICULO");
            Imp("2 - LISTAR TODOS LOS ARTICULOS");
            Imp("3 - MODIFICAR UN ARTICULO");
            Imp("4 - ELIMINAR UN ARTICULO");
            Imp("5 - VOLVER AL MENÚ ANTERIOR");
            
            
            opcion = pideInt(scanner, msg);

            switch(opcion){
                case 1: menuCrearArticulos(scanner, articulos, categorias);
                //Imp("CREAR ARTICULO");           
                break;
                case 2:Imp("LISTANDO TODOS LOS ARTICULOS");
                        menuMostrarArticulos(scanner, articulos);

                        //Falta hacer que muestre los articulos       
                //mostrarArrayArticulosElectronicos(articulos);
                break;
                
                case 3:Imp("MODIFICAR UN ARTICULO");
                break;
                case 4:Imp("ELIMINAR UN ARTICULO");
                break;
                case 5: Imp("5 - VOLVER AL MENÚ ANTERIOR");
                        seguir = false;
                        //System.out.println("Seguir es: "+seguir);
                break;
                default:
                        //Esto desde mi punto de vista funciona como un control de errores
                        //porque pide exactitud y el while se encarga de seguir pidiendo en caso
                        //  de poner algo que no sea el número de opción válida.
                        Imp("Ingrese una opción válida");
                      
            }
        }while(seguir == true);
            
    }
    public static void menuCrearArticulos(Scanner scanner, ArrayList<Articulo> articulos, ArrayList<Categoria> categorias){
        Imp("MENÚ DE ARTÍCULOS");
        int opcion;
        boolean seguir = true;
        String msg = "Ud. Ingresó un caracter que no es un número\n Ingrese un número de opción válida";
        do{
            Imp("1 - CREAR ARTÍCULO ELECTRÓNICO");
            Imp("2 - CREAR ARTÍCULO ALIMENTICIO");
            Imp("5 - VOLVER AL MENÚ ANTERIOR");
            opcion = pideInt(scanner, msg);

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
                case 5: Imp("5 - VOLVER AL MENÚ ANTERIOR");
                        seguir = false;
                        //System.out.println("Seguir es: "+seguir);
                break;
                default:
                        //Esto desde mi punto de vista funciona como un control de errores
                        //porque pide exactitud y el while se encarga de seguir pidiendo en caso
                        //  de poner algo que no sea el número de opción válida.
                        Imp("Ingrese una opción válida");
                      
            }
        }while(seguir == true);
    }
    public static void menuMostrarArticulos(Scanner scanner, ArrayList<Articulo> articulos){
    Imp("MENÚ DE MOSTRAR ARTÍCULOS");
        int opcion;
        boolean seguir = true;
        String msg = "Ud. Ingresó un caracter que no es un número\n Ingrese un número de opción válida";
        do{
            Imp("1 - MOSTRAR ARTÍCULOS ELECTRÓNICOS");
            Imp("2 - MOSTRAR ARTÍCULOS ALIMENTICIOS");
            
            Imp("5 - VOLVER AL MENÚ ANTERIOR");
            opcion = pideInt(scanner, msg);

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
                case 5: Imp("5 - VOLVER AL MENÚ ANTERIOR");
                        seguir = false;
                        //System.out.println("Seguir es: "+seguir);
                break;
                default:
                        //Esto desde mi punto de vista funciona como un control de errores
                        //porque pide exactitud y el while se encarga de seguir pidiendo en caso
                        //  de poner algo que no sea el número de opción válida.
                        Imp("Ingrese una opción válida");
                      
            }
        }while(seguir == true);    
    }
    public static void menuCategorías(){
        //falta
    }
    //Mostrar articulo me falla, hago crear artículo para los electrónicos
    //  y después cuando me ande para el general artículo lo cambio
    public static Categoria eligeCategoria(int codigo){
        //falta hacer que elija una categoría del AraryList
        // tiene que usar el codigo
        Categoria categoriaHardcodeada = new Categoria("teclados",1,"son teclados, Loco! ¿qué más querés?");
        return categoriaHardcodeada;
    }
    public static void mostrarArrayArticulosElectronicos(ArrayList<ArticuloElectronico> articulosElectronicos){
        for(ArticuloElectronico articuloE : articulosElectronicos){
            Imp(articuloE.toString());
        }
    }
        public static void mostrarArrayArticulosAlimenticios(ArrayList<ArticuloAlimenticio> articulosAlimenticios){
        for(ArticuloAlimenticio articuloA : articulosAlimenticios){
            Imp(articuloA.toString());
        }
    }
    public static void main(String[] args) throws Exception {
        ArrayList<Articulo> articulos = new ArrayList<>();
        //ArrayList<ArticuloElectronico> articulosElectronicos = new ArrayList<>();
        //ArrayList<ArticuloAlimenticio> articulosAlimenticios = new ArrayList<>();
        ArrayList<Categoria> categorias = new ArrayList<>();

        //harcodeo las categorías para poder seguir las pruebas.
        Categoria categoriaA = new Categoria("CategoriaA", 1, "Categoría harcodeada A");
        Categoria categoriaB = new Categoria("CategoriaB", 2, "Categoría harcodeada B");
        categorias.add(categoriaA);
        categorias.add(categoriaB);
        //lo llamo sc apropósito como ayuda conceptual, sólo se llama sc dentro de main, luego es scanner
        //  u otro nombre.
        Scanner sc = new Scanner(System.in); 
        boolean seguir = true;
        
        do{
            Imp("***Sistema de alta, baja y modificación por consola***");
            Imp("Ideal para Emergencias en las que no funcione el sistema principal o haya conexión limitada");
            Imp("Seleccione una opción de la 1 a la 3(SALIR)");
            Imp("1 - MENÚ DE ARTÍCULOS");
            Imp("2 - MENÚ DE CATEGORÍAS");
            Imp("3 - SALIR");
            int opcion;
            String msg = "Ud. Ingresó un caracter que no es un número\n Ingrese un número de opción válida";
            opcion = pideInt(sc, msg);

            switch(opcion){
                case 1: menuArticulos(sc, articulos, categorias);
                break;
                case 2:Imp("MENÚ DE CATEGORÍAS");
                        System.out.println("SÓLO MUESTRA POR EL MOMENTO. PLACEHOLDER"); 
                break;
                case 3: Imp("3 - ELIGIÓ SALIR");
                        seguir = false;
                        //System.out.println(seguir);
                break;
                default://System.out.println(seguir);
                        Imp("Ingrese una opción válida");
                      
            }
              }
        while(seguir == true);
        sc.close();
    }
}
