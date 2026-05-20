import java.util.Scanner;


public class PruebaPidePalabra {
    public static void Imp(String aImprimir){
    System.out.println(aImprimir);
    }
    public static void main (String Args[]){
        Scanner scanner = new Scanner(System.in);
        boolean esCorrecto =  false;
        String mensaje = "lalaggggg";
        //Me dice que la variable entero puede no haber sido iniciada y no me falla, por eso lo relleno.
        String palabra = "vacío";
        //También podría usar (!esCorrecto) porque son booleanos en vez de (esCorrecto == false)
        while(!esCorrecto){
            try{
                Imp("Intentando ingresar TEXTO"); 
                palabra = scanner.nextLine();
                esCorrecto = true;
                Imp("El TEXTO escrita fue : " + palabra);
                Imp("se cambió esCorrecto a true"); 
            }
            catch(Exception mal){
                Imp(mensaje);
                Imp("palabra en mal es: "+palabra);
                scanner.next();
                Imp("palabra en mal después de next es: "+palabra);
                //Recordar: método next() es requerido para limpiar el buffer del Scanner, sino, según Gemini,
                //sigue intentando leer la basura que quedó anteriormente.
            }finally{
                Imp("Ud ingresó: " + palabra);
            }
        }
        scanner.close();
    }
    
}
