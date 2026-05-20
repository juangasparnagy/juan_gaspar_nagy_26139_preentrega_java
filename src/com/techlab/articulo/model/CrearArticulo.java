package com.techlab.articulo.model;

import com.techlab.articulo.utils.ValidaArticuloCodigo;
import com.techlab.articulo.utils.CompararPalabra;
import java.util.ArrayList;
import java.util.Scanner;

// Falta ajustar CREAR ARTÍCULO ALIMENTICIO que elija categoria como electro.
//Esta clase sólo usa métodos, no se instancia
public class CrearArticulo {
    public static void crearArticulo(Scanner scanner, ArrayList<Articulo> articulos, int rubro, ArrayList<Categoria> categorias){
        switch(rubro){
            case 1: crearArticuloElectronico(scanner, articulos, categorias);
            break;
            case 2: crearArticuloAlimenticio(scanner, articulos, categorias);
            break;
            default: System.out.println("Error. No se entiende el rubro, no se pudo crear");
        }
    }
    public static void crearArticuloNew(Scanner scanner, ArrayList<Articulo> articulos, int rubro, ArrayList<Categoria> categorias){
        System.out.println("creando artículo...");
        //para pruebas
        Categoria categoriaHardcodeada = new Categoria("teclados",1,"son teclados, Loco! ¿qué más querés?");
        String nombre;
        String detalleEspecifico;
        Categoria categoria;
        int codigo;
        int diasGarantia;
        int diasVencimiento;
        double precio; //falta manejarlo después para convertir entero a double.
        boolean codigoValido = false;
        boolean nombreValido = false;
        boolean noExisteCategoria = false;

        noExisteCategoria = categorias.isEmpty();
        if(noExisteCategoria){
            System.out.println("No se puede cargar artículo porque no existe ninguna categoría");
            System.out.println("vuelva al menú de Categorías y cargue al menos una.");
            return;
        }
        System.out.println("Ingrese código de artículo");
        do{
            codigo = PideEntero.pideInt(scanner, "Ingrese un código válido");
            codigoValido = ValidaArticuloCodigo.validarArticuloCodigo(articulos, codigo);
        }while(codigoValido == false);
        System.out.println("Ingrese nombre");
        //nombre = PidePalabra.pidePalabra(scanner, "Ingrese un nombre válido");
        do{
            nombre = PidePalabra.pidePalabra(scanner, "Ingrese un nombre válido");
            ArrayList<String> palabras = new ArrayList<>();
            for(Articulo articuloTemp : articulos){
                palabras.add(articuloTemp.getNombre());
            }
            //compara palabra devuelve true si es igual
            nombreValido = !CompararPalabra.comparaPablabraArrayList(palabras, nombre, "nombre repetido, ingrese otro nombre");
        }while(nombreValido == false);

        System.out.println("Ingrese detalle específico");
        detalleEspecifico = PidePalabra.pidePalabra(scanner, "Ingrese un detalle específico válido");
        System.out.println("Ingrese codigo de artículo");
        //este funciona pero sin validación
        //codigo = PideEntero.pideInt(scanner, "Ingrese un código válido");
        System.out.println("Ingrese precio");
        precio = PideEntero.pideInt(scanner, "Ingrese un precio válido");
        //Imp("Después de pedir precio");
        System.out.println("elija categor1a");

        for(Categoria categoriaTemp : categorias){
            System.out.println("código: " + categoriaTemp.getCodigo()
            + ", " + categoriaTemp.getNombre() 
            + ", " + categoriaTemp.getDescripcion());
        }
        boolean categoriaTest = false;
        while(categoriaTest == false){
            try{
                int intTemp = PideEntero.pideInt(scanner, "Categoría incorrecta");
                //ojo, esto puede que falle si el ArrayList de categorías está vacío
                categoria = categorias.get(intTemp - 1); // va -1 por el índice de ArrayList
                System.out.println("Ud. Eligió: " + categoria.toString());
                categoriaTest = true;
                }
            catch(Exception categoriaInexistente){
                                System.out.println("Ingrese una categoría válida");
                                scanner.next();
                }
            }
        //Acá creo el artículo de clase pero no le asigno subclase hasta después del switch
        //para evitar problemas al introducirlo en el ArrayList de Articulos
        Articulo articulo;
        switch(rubro){
            case 1: System.out.println("Ingrese dias de garantía");
                    diasGarantia = PideEntero.pideInt(scanner, "Ingrese cantidad de días válida");
                    articulo = new ArticuloElectronico(codigo, nombre, precio, categoriaHardcodeada, diasGarantia, detalleEspecifico);
                    articulos.add(articulo);
                    System.out.println("Ingresado:");
                    System.out.println(articulo.toString());
            break;
            case 2: System.out.println("Ingrese días para caducidad");
                    diasVencimiento = PideEntero.pideInt(scanner, "Ingrese cantidad de días válida");
                    articulo = new ArticuloAlimenticio(codigo, nombre, precio, categoriaHardcodeada, diasVencimiento, detalleEspecifico);
                    articulos.add(articulo);
                    System.out.println("Ingresado:");
                    System.out.println(articulo.toString());
            break;
            default: System.out.println("Error. No se entiende el rubro, no se pudo crear");
        }
        //intenté agregar el articulo después del swith, pero me dice que pudo no haber sido inicializado
        //por eso tuve que duplicar el código.
                
    }

    public static void crearArticuloElectronico(Scanner scanner, ArrayList<Articulo> articulos, ArrayList<Categoria> categorias){
        System.out.println("creando artículo Electrónico...");
        Categoria categoriaHardcodeada = new Categoria("teclados",1,"son teclados, Loco! ¿qué más querés?");
        //ArticuloElectronico articuloElectronicoHardcodeado = new ArticuloElectronico(1, "gandas", 5000,categoriaHardcodeada, 180, "teclado mecánico posta");
        String nombre;
        String detalleEspecifico;
        Categoria categoria;
        int codigo;
        int diasGarantia;
        double precio; //falta manejarlo después para convertir entero a double.
        boolean codigoValido = false;
        boolean nombreValido = false;
        
        System.out.println("Ingrese código de artículo");
        do{
            codigo = PideEntero.pideInt(scanner, "Ingrese un código válido");
            codigoValido = ValidaArticuloCodigo.validarArticuloCodigo(articulos, codigo);
        }while(codigoValido == false);
        System.out.println("Ingrese nombre");
        //nombre = PidePalabra.pidePalabra(scanner, "Ingrese un nombre válido");
        do{
            nombre = PidePalabra.pidePalabra(scanner, "Ingrese un nombre válido");
            ArrayList<String> palabras = new ArrayList<>();
            for(Articulo articuloTemp : articulos){
                palabras.add(articuloTemp.getNombre());
            }
            //compara palabra devuelve true si es igual
            nombreValido = !CompararPalabra.comparaPablabraArrayList(palabras, nombre, "nombre repetido, ingrese otro nombre");
        }while(nombreValido == false);

        System.out.println("Ingrese detalle específico");
        detalleEspecifico = PidePalabra.pidePalabra(scanner, "Ingrese un detalle específico válido");
        System.out.println("Ingrese codigo de artículo");
        //este funciona pero sin validación
        //codigo = PideEntero.pideInt(scanner, "Ingrese un código válido");
        System.out.println("Ingrese precio");
        precio = PideEntero.pideInt(scanner, "Ingrese un precio válido");
        //Imp("Después de pedir precio");
        System.out.println("elija categor1a");
        //falta hacer que elija categoría
        
        for(Categoria categoriaTemp : categorias){
            System.out.println("código: " + categoriaTemp.getCodigo()
            + ", " + categoriaTemp.getNombre() 
            + ", " + categoriaTemp.getDescripcion());
        }
        

        boolean categoriaTest = false;
        while(categoriaTest == false){
            try{
                int intTemp = PideEntero.pideInt(scanner, "Categoría incorrecta");
                //ojo, esto puede que falle si el ArrayList de categorías está vacío
                categoria = categorias.get(intTemp - 1); // va -1 por el índice de ArrayList
                System.out.println("Ud. Eligió: " + categoria.toString());
                categoriaTest = true;
                
                // for(Categoria categoriaTemp : categorias){
                //     System.out.println(categoriaTemp.toString());
                //     if(categoriaTemp.getCodigo() == intTemp){
                //         categoria = categorias.get(intTemp);
                //         categoriaTest = true;
                //         }else{
                //             //System.out.println("Ud ingresó: " + String.valueOf(intTemp));
                //             //scanner.nextLine();
                //             //break;
                //         }  
                //  }
            }
            catch(Exception categoriaInexistente){
                                System.out.println("Ingrese una categoría válida");
                                scanner.next();
            }
            }
        //categoria = eligeCategoria(codigo);
        System.out.println("Ingrese dias de garantía");
        diasGarantia = PideEntero.pideInt(scanner, "Ingrese cantidad de días válida");
        
        
        //Esto dice Gise que está mal, dice que hay que crearlo como articulo y
        //luego recién después hay que asigrnarle new ArticuloElectronico(..etc).
        //osea
        /*
        Articulo articulo
        articulo = new ArticuloElectronico(codigo, nombre, precio, categoriaHardcodeada, diasGarantia, detalleEspecifico)
        articulos.add(articulo);
        */
        ArticuloElectronico articulo = new ArticuloElectronico(codigo, nombre, precio, categoriaHardcodeada, diasGarantia, detalleEspecifico);
        articulos.add(articulo);
        System.out.println("Ingresado:");
        System.out.println(articulo.toString());
    }
    public static void crearArticuloAlimenticio(Scanner scanner, ArrayList<Articulo> articulos, ArrayList<Categoria> categorias){
        System.out.println("creando artículo Alimenticio...");
        Categoria categoriaHardcodeada = new Categoria("enlatados",1,"porotos");
        //ArticuloElectronico articuloElectronicoHardcodeado = new ArticuloElectronico(1, "gandas", 5000,categoriaHardcodeada, 180, "teclado mecánico posta");
        String nombre;
        String detalleEspecifico;
        Categoria categoria;
        int codigo;
        int diasVencimiento;
        double precio; //falta manejarlo después para convertir entero a double.
        boolean codigoValido = false;
        boolean nombreValido = false;

        System.out.println("Ingrese código de artículo");
        do{
            codigo = PideEntero.pideInt(scanner, "Ingrese un código válido");
            codigoValido = ValidaArticuloCodigo.validarArticuloCodigo(articulos, codigo);
            if(!codigoValido){
                System.out.println("Ingrese un código válido");
            };
        }while(codigoValido == false);
        System.out.println("Ingrese nombre");
        //nombre = PidePalabra.pidePalabra(scanner, "Ingrese un nombre válido");
                do{
            nombre = PidePalabra.pidePalabra(scanner, "Ingrese un nombre válido");
            ArrayList<String> palabras = new ArrayList<>();
            for(Articulo articuloTemp : articulos){
                palabras.add(articuloTemp.getNombre());
            }
            //compara palabra devuelve true si es igual
            nombreValido = !CompararPalabra.comparaPablabraArrayList(palabras, nombre, "nombre repetido, ingrese otro nombre");
        }while(nombreValido == false);
        System.out.println("Ingrese detalle específico");
        detalleEspecifico = PidePalabra.pidePalabra(scanner, "Ingrese un detalle específico válido");
        System.out.println("Ingrese precio");
        precio = PideEntero.pideInt(scanner, "Ingrese un precio válido");
        System.out.println("elija categor1a");
        //falta hacer que elija categoría
        //categoria = eligeCategoria(codigo);
                System.out.println("elija categor1a");
        //falta hacer que elija categoría
        
        for(Categoria categoriaTemp : categorias){
            System.out.println("código: " + categoriaTemp.getCodigo()
            + ", " + categoriaTemp.getNombre() 
            + ", " + categoriaTemp.getDescripcion());
        }
        

        boolean categoriaTest = false;
        while(categoriaTest == false){
            try{
                int intTemp = PideEntero.pideInt(scanner, "Categoría incorrecta");
                //ojo, esto puede que falle si el ArrayList de categorías está vacío
                categoria = categorias.get(intTemp - 1); // va -1 por el índice de ArrayList
                System.out.println("Ud. Eligió: " + categoria.toString());
                categoriaTest = true;
                
                // for(Categoria categoriaTemp : categorias){
                //     System.out.println(categoriaTemp.toString());
                //     if(categoriaTemp.getCodigo() == intTemp){
                //         categoria = categorias.get(intTemp);
                //         categoriaTest = true;
                //         }else{
                //             //System.out.println("Ud ingresó: " + String.valueOf(intTemp));
                //             //scanner.nextLine();
                //             //break;
                //         }  
                //  }
            }
            catch(Exception categoriaInexistente){
                                System.out.println("Ingrese una categoría válida");
                                scanner.next();
            }
            }
        System.out.println("Ingrese días para caducidad");
        diasVencimiento = PideEntero.pideInt(scanner, "Ingrese cantidad de días válida");
        

        //Esto dice Gise que está mal, dice que hay que crearlo como articulo y
        //luego recién después hay que asigrnarle new ArticuloElectronico(..etc).
        //osea
        /*
        Articulo articulo
        articulo = new ArticuloAlimenticio(codigo, nombre, precio, categoriaHardcodeada, diasVencimiento, detalleEspecifico);
        articulos.add(articulo);
        */
        ArticuloAlimenticio articulo = new ArticuloAlimenticio(codigo, nombre, precio, categoriaHardcodeada, diasVencimiento, detalleEspecifico);
        articulos.add(articulo);
        System.out.println("Ingresado:");
        System.out.println(articulo.toString());
    }
}
