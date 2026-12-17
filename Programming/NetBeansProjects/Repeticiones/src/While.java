
import java.io.PrintStream;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


public class While {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
 
       /*int contador = 0;
        while(contador<100){
            System.out.print("-");
            contador++; */
      
        /*System.out.println("Cuantos carácteres - quieres escribir?");
       int contadorUsuari = s.nextInt();
       s.nextLine();
       int contador = 0;
        while(contador<contadorUsuari){
            System.out.print("-");
            contador++; */
        
 /* 3 System.out.print("Introdueix un número: ");
        int limit = s.nextInt();

        int i = 0;
        while (i <= limit) {
            if (i % 3 == 0) {
                System.out.println(i);
            }
            i++;
        }

        s.close(); */

  /* 4      int suma = 0;
        int numero;

        System.out.print("Introdueix un número (0 per acabar): ");
        numero = s.nextInt();

        while (numero != 0) {
            suma += numero;
            System.out.print("Introdueix un número (0 per acabar): ");
            numero = s.nextInt();
        }

        System.out.println("La suma total és: " + suma);
        s.close();  */
  
 /* 5 int secret = 7;
 int intent;
    System.out.print("Endevina el número secret: ");
 intent = s.nextInt();
 while (intent != secret) {
    System.out.println("Incorrecte, torna-ho a provar.");
    System.out.print("Endevina el número secret: ");
 intent = s.nextInt();
        }
    System.out.println("Correcte! Has encertat.");
        s.close(); */
/*7 int secret = 7;
int intents = 0;
int intent = 0;
boolean encertat = false;
while (intents < 3 && !encertat) {
    System.out.print("Endevina el número secret: ");
intent = s.nextInt();
    intents++;

if (intent == secret) {
encertat = true;
} else if (intents < 3) {
    System.out.println("Incorrecte, et queden " + (3 - intents) + " intents.");
            }
        }
if (encertat) {
    System.out.println("Correcte! Has encertat en " + intents + " intent(s).");
        } else {
    System.out.println("Has esgotat els intents. El número era " + secret + ".");
        }
            s.close();
    */

}

        
    }
    

