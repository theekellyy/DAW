package excepcions;

import java.io.PrintStream;
import java.util.InputMismatchException;
import java.util.Scanner;


public class Excepcions {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static void main(String[] args) {
    Scanner s = new Scanner(System.in);

        System.out.println("Introdueix un numero:");
        try {
        int numero = s.nextInt();
            s.nextLine();
        System.out.println("Has introduit " + numero);
        }catch(InputMismatchException ime){
            System.out.println("No es valido introducir letras.");
        }
    }
    
}
