/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package condicionals;

import java.io.PrintStream;
import java.util.Scanner;

/**
 *
 * @author kellyaruna
 */
public class Condicionals {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

     /*if1   System.out.println("Type any number:");
        int num1 = s.nextInt();
        s.nextLine();
        System.out.println("Type any number again");
        int num2 = s.nextInt();
        s.nextLine();
        if (num1 == num2) {
            System.out.println("The numbers are the same");
        } else {
            System.out.println("The numbers are different");
        } */
     
     /* if2   System.out.println("Introduce a number:");
        int number = s.nextInt();
        s.nextLine();
        if (number%10 == 0 ) {
            System.out.println("It is multiple of the number 10");
        } else { 
            System.out.println("It's not multiple of the number 10");
        } */
     
  /* if3      System.out.println("Introduce a number:");
        int number = s.nextInt();
        s.nextLine();
        if (number >=50 && number <=100){
            System.out.println("The number is in between 50 and 100!");
        } else {
            System.out.println("The number isn't between 50 and 100");
        }
        */
  
      /*if4  System.out.println("Introduce a number:");
            int num1 = s.nextInt();
                    s.nextLine();
        System.out.println("Introduce another number:");
            int num2 = s.nextInt();
                    s.nextLine();
         if (num1==num2) {
             System.out.println("These numbers are the same!");
        } else if (num1>num2) { 
             System.out.println("The bigger number is: " + num1);
           
        } else { 
             System.out.println("The bigger number is: " + num2);
        } */
      
 /* if5       System.out.println("Introduce first number");
        int num1 = s.nextInt();
            s.nextLine();
        System.out.println("Introduce second number");
        int num2 = s.nextInt();
            s.nextLine();
        System.out.println("Introduce third number");
        int num3 = s.nextInt();
            s.nextLine();
        if (num1 >= num2 && num2 >= num3) {
        System.out.println(num1 + ", " + num2 + ", " + num3);
} 
       else if (num1 >= num3 && num3 >= num2) {
            System.out.println(num1 + " , " + num3 + " , " + num2 );  
        }
       else if (num2 >= num1 && num1 >= num3){
            System.out.println(num2 + " , " + num1 + " , " + num3);
       } 
       else if (num2 >= num3 && num3 >= num1){
            System.out.println(num2 + " , " + num3 + " , " + num1);
       } 
       else if (num3 >= num1 && num1 >= num2){
            System.out.println(num3 + " , " + num1 + " , " + num2);
       } 
       else if (num3 >= num2 && num2 >= num1){
            System.out.println(num3 + " , " + num2 + " , " + num1);
       }  */
 
       /* if6 System.out.println("Introduce a number of a month from 1 to 12:");
        int month = s.nextInt();
            s.nextLine();
        if (month == 3 || month == 4 ||month ==5) {
            System.out.println("Spring");
        } 
        else if (month == 6 || month == 7 || month == 8) { 
            System.out.println("Summer");
        } 
        else if (month == 9 || month == 10 || month == 11){
            System.out.println("Autumn");
        }
        else if (month ==12 || month == 1 || month == 2){
            System.out.println("Winter");
        } */
       
   /* if7     System.out.println("Introduce the exam grade:");
        double grade = s.nextDouble();
                s.nextLine();

            if (grade < 5) {
        System.out.println("Suspès");
    } else if (grade < 6) {
        System.out.println("Aprovat");
    } else if (grade < 7) {
        System.out.println("Bé");
    } else if (grade < 9) {
        System.out.println("Notable");
    } else if (grade < 10) {
        System.out.println("Excel·lent");
    } else if (grade == 10) {
        System.out.println("Matrícula d'honor");
    } else {
        System.out.println("Invalid grade");
    } */
        
    }

}
