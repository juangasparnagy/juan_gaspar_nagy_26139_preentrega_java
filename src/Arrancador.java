import java.util.Scanner;

public class Arrancador {
    public static void main (String Args[]){
        Scanner ss = new Scanner(System.in);
        System.out.println("Ingrese nombre carajo!");
        //recién acá es cuando se pide
        String nombre = ss.nextLine();
        int stock = 0;
        System.out.println("el nombre es: "+nombre);
        System.out.println("Ingrese Stock!");
        boolean err = true;
        while(err == true){
            try{
             stock = ss.nextInt();
             System.out.println("Cantidad de stock cambiada a: " + stock);
             err = false;
            }catch(Exception e){
                System.out.println("hay un error y es: ");
                System.out.println(e.toString());
                System.out.println("err es: " + err);
                break;
            }
        }
        boolean gotCorrect = false;
        while(!gotCorrect){
        System.out.println("ants del try");
            try{
            //your logic
            System.out.println("gotCorrect Ingrese Stock gotCorrect!");
            stock = ss.nextInt();
            System.out.println("cambiada a: " + stock);
            gotCorrect = true;
            System.out.println("FUNCIONÓ TRY");
        }catch(Exception e){
                System.out.println("hay un error y es: ");
                System.out.println(e.toString());
                System.out.println("gotCorrect es : " + err);
                System.out.println("ESTO ES DEL CATCH");
                ss.next(); //requerido para limpiar el buffer del Scanner, sino, según Gemini,
                            // sigue intentando leer la basura que quedó anteriormente.
         }
        System.out.println("DESPUÉS del try ADENTRO DEL WHILE");
        }

        ss.close();
    }
    
}
