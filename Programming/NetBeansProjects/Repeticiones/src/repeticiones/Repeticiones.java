/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package repeticiones;

import java.io.PrintStream;
import java.util.Scanner;

/**
 *
 * @author kellyaruna
 */
public class Repeticiones {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
   /*1 for (int i = 100; i>= 1; i--){
        System.out.println(i);
    } */
   
  /*2  System.out.println("What range do you want to show, first number:");
    int num1 = s.nextInt();
        s.nextLine();  
    System.out.println("Second number:");
    int num2 = s.nextInt();
        s.nextLine();      
    for (int i = num1; i>= num2; i--){
        System.out.println(i);
    } */
/*int contador = 0; 
for (int i = 1; i<=100; i+=2){
      System.out.println(i);
      System.out.println();
      contador++;
  }       System.out.println("Total numbers is: " + contador);
*/

 /*       System.out.println("Introdueix un numero per multiplicar:");
        int num = s.nextInt();
            s.nextLine();
        for (int i=1; i<=10; i++){
            int resu=num*i;
            System.out.println(num+"x"+i+"= "+resu);
        } */
 
     
/*System.out.println("Introduce 5 numeros:");
int sumatotal = 0;

for (int i = 1; i <= 5; i++) {
    System.out.println("Numero " + i + ":");
    int num = s.nextInt();
    s.nextLine();
    sumatotal += num;
}

double mitjana = sumatotal / 5.0;
System.out.println("La media es: " + mitjana);
       
  */
 
for (int i = 1; i <= 10; i++){
    System.out.println("Radio " +i+" -> Área");
}

    }
    
}
