
import java.io.PrintStream;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author kellyaruna
 */
public class Switch {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
/* 1        System.out.println("Introduce a day in a week from 1 to 7:");
        int weekday = s.nextInt();
        s.nextLine();
        switch (weekday) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Dia laborable");
       break;
            case 6:
            case 7:
                System.out.println("Dia no laborable");
       break;
            default:
                System.out.println("Dia no valido");
            
        }   */

     /* 2   System.out.println("Introduce a number of any month:");
        int month = s.nextInt();
            s.nextLine();
        switch (month) {
            case 1:
                System.out.println("January");
                break;
            case 2:
                System.out.println("February");
                break;
           case 3:
                System.out.println("March");
                break;
            case 4:
                System.out.println("April");
                break;
           case 5:
                System.out.println("May");
                break;
            case 6:
                System.out.println("June");
                break;
           case 7:
                System.out.println("July");
                break;
            case 8:
                System.out.println("August");
                break;
           case 9:
                System.out.println("September");
                break;
            case 10:
                System.out.println("October");
                break;
           case 11:
                System.out.println("November");
                break;
            case 12:
                System.out.println("December");
                break;
            default:
                System.out.println("Invalid month");
        } */
     
        System.out.println("Introduce age:");
        int age = s.nextInt();
            s.nextLine();
        switch (age) {
            case 3:
            case 4:
            case 5:
                System.out.println("Infantil");
          break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
                System.out.println("Primaria");
           break;
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
                System.out.println("Secundaria");
          break;
            default:
                System.out.println("Edad no valida");
        }
    }
    
}
