
import java.io.PrintStream;
import java.util.Scanner;

public class DoWhile {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
   /*     int numero;

        do {
            System.out.println("Introduce un numero positivo para comenzar la cuenta atras:");
            numero = s.nextInt();

            if (numero <= 0) {
                System.out.println("El número tiene que ser positivo.");
            }
        } while (numero <= 0);

        do {
            System.out.println(numero);
            numero--;
        } while (numero >= 0);

        s.close();
        
        */
   
        System.out.println("Crea un nombre d'usuari");
        String nomusuari = s.nextLine();
        char confirmacion;
    }
    
}
