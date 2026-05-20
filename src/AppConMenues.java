import com.techlab.articulo.model.Articulo;
import com.techlab.articulo.model.ArticuloElectronico;
import com.techlab.articulo.model.ArticuloAlimenticio;
import com.techlab.articulo.model.Categoria;
import com.techlab.articulo.model.TextoNoVacio;
import com.techlab.articulo.model.PideEntero;
import com.techlab.articulo.model.CrearArticulo;
import com.techlab.articulo.model.MostrarArticulos;
import com.techlab.articulo.menus.MenuArticulos;
import com.techlab.articulo.menus.MenuCategorias;
import com.techlab.articulo.menus.MenuGeneral;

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

public class AppConMenues {

    //me falla porque me dice que menuGeneral.ejecutarMenuGeneral();
    // no tiene acceso al scanner, no entiendo porqué si viene por constructor.
    //

    public static void main(String[] args) throws Exception {
        
        //Esto se reemplaza en el futuro con repositorios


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

        MenuGeneral menuGeneral = new MenuGeneral(sc, "Menú General", articulos, categorias);
        menuGeneral.ejecutarMenuGeneral();
        
        //En caso que no se cierre el scanner
        sc.close();
    }
}
