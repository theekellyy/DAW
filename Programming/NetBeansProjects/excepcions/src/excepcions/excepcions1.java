package excepcions;

import java.io.PrintStream;
import java.util.InputMismatchException;
import java.util.Scanner;

public class excepcions1 {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        /* 1      try{ System.out.println("Introdueix un numero:");
        String numero1 = s.next();
            s.nextLine();
        int num1 = Integer.parseInt(numero1);
        System.out.println("El numero es: "+ num1);
        
       }catch(NumberFormatException ime){
           System.out.println("Formato no disponible");
       }
         */
 /* 1     try{ System.out.println("Cuantos caramelos tienes?");
        int caramelos = s.nextInt();
            s.nextLine();
        System.out.println("Con cuantos amigos los quieres repartir?");
        int amigos = s.nextInt();
            s.nextLine();
        int resultado = (caramelos/amigos);
            System.out.println("Cada uno de tus amigos recibira " +resultado+ " caramelos.");
       }catch(InputMismatchException | ArithmeticException ime){
           System.err.println("Error!!");
       } */
 /*     System.out.println("Introduce your age:");
        int age = s.nextInt();
            s.nextLine();
       try {
        if (age < 18) {
        throw new IllegalArgumentException("Acces denied.");
        }
        } catch (IllegalArgumentException e) {
        System.err.println(e.getMessage());
        } */
        System.out.println("What amount of discount do you want to apply:");
        double voucher = s.nextInt();
        s.nextLine();
        try {
            if (voucher < 0 || voucher > 50) {
                throw new IllegalArgumentException("The discount is only from 0% to 50%.");
            }
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
        if (voucher > 0 || voucher <= 50) {
            double fp = (1 - voucher / 100.0);
            System.out.println("The final price will be: " + fp + "€");
        }

        System.out.println("Give a number from 1 to 10:");
        int numuser = s.nextInt();
        s.nextLine();
        //if 

    }

}
