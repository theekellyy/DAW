/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ParcelesKellyAruna;

import java.io.PrintStream;
import java.util.Scanner;

/**
 *
 * @author kellyaruna
 */
public class Actividad3 {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static final int PRICE_PARCEL1=29;
    public static final int PRICE_PARCEL2=21;
    public static void main(String[] args) {
        //ponme un 10 laura que me lo he currado muchooo!!
        Scanner s = new Scanner(System.in);
        System.out.println("Please introduce your full government name:");
        String fullname = s.nextLine();
        System.out.println("Welcome! " + fullname + ". Let's start with the measurements.");
        System.out.println("Please introduce the name for the first parcel");
        String parcel1 = s.nextLine();
        System.out.println("Please introduce the name for the second parcel");
        String parcel2 = s.nextLine();
        String encrypted1 = parcel1.replace('a', '*');
        encrypted1 = encrypted1.replace('e', '*');
        encrypted1 = encrypted1.replace('i', '*');
        encrypted1 = encrypted1.replace('o', '*');
        encrypted1 = encrypted1.replace('u', '*');
        encrypted1 = encrypted1.replace('A', '*');
        encrypted1 = encrypted1.replace('E', '*');
        encrypted1 = encrypted1.replace('I', '*');
        encrypted1 = encrypted1.replace('O', '*');
        encrypted1 = encrypted1.replace('U', '*');
        String encrypted2 = parcel2.replace('a', '*');
        encrypted2 = encrypted2.replace('e', '*');
        encrypted2 = encrypted2.replace('i', '*');
        encrypted2 = encrypted2.replace('o', '*');
        encrypted2 = encrypted2.replace('u', '*');
        encrypted2 = encrypted2.replace('A', '*');
        encrypted2 = encrypted2.replace('E', '*');
        encrypted2 = encrypted2.replace('I', '*');
        encrypted2 = encrypted2.replace('O', '*');
        encrypted2 = encrypted2.replace('U', '*');
        System.out.println("Introduce the length of " + parcel1);
        double length1 = s.nextDouble();
        s.nextLine(); 
        System.out.println("Now introduce the width of " + parcel1);
        double width1 = s.nextDouble();
        s.nextLine();
         System.out.println("Introduce the length of " + parcel2);
        double length2 = s.nextDouble();
        s.nextLine(); 
        System.out.println("Now introduce the width of " + parcel2);
        double width2 = s.nextDouble();
        s.nextLine();
        double area1 = length1*width1;
        double area2 = length2*width2;
        double perimeter1 = 2*(length1+width1);
        double perimeter2 = 2*(length2+width2);
        double totalprice1 = perimeter1*PRICE_PARCEL1;
        double totalprice2 =  perimeter2*PRICE_PARCEL2;
        int budget = 3500;
        double WallMeters = (double)budget/(double)PRICE_PARCEL1;
        int funding = 3000;
        double totalarea = area1+area2;
        double aidPerSquareMeter = (double)funding/totalarea;
        System.out.println("The area of " + parcel1 + " is: " + area1 + "m\u00B2");
        System.out.println("The area of " +parcel2 + " is: " + area2 + "m\u00B2");
        System.out.println("The perimeter of " + parcel1 + " is: " + perimeter1 + "m");
        System.out.println("The perimeter of " + parcel2 +" is: " + perimeter2 + "m");
        System.out.println("The total price of " + parcel1 + " would be: " + totalprice1 + "€");
        System.out.println("The total price of " + parcel2 + " would be: " + totalprice2 + "€");
        System.out.println("With the budget for " + parcel1 + " we can build: " + WallMeters + "m" + " of wall");
        System.out.println("With the helping fund we could grass up about: " + aidPerSquareMeter +"€/"+"m\u00B2");
        System.out.println("The secret code of the first parcel is: " + encrypted1);
        System.out.println("The secret code of the second parcel is: " + encrypted2);
        System.out.println("Search the name:");
        String find1 = s.nextLine();  
        boolean inparcel1 = parcel1.contains(find1);
        boolean inparcel2 = parcel2.contains(find1);
        boolean found = inparcel1 || inparcel2;
        System.out.println("Does any parcel contain that name? " + found);
      
           
        
    }
    
}
