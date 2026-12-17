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
public class Actividad2 {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static final int PRICE_PARCEL1=29;
    public static final int PRICE_PARCEL2=21;
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Introduce the length of the parcel 1:");
        double length1 = s.nextDouble();
        s.nextLine(); 
        System.out.println("Now introduce the width of the parcel 1:");
        double width1 = s.nextDouble();
        s.nextLine();
         System.out.println("Introduce the length of the parcel 2:");
        double length2 = s.nextDouble();
        s.nextLine(); 
        System.out.println("Now introduce the width of the parcel 2:");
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
        System.out.println("The area of the first parcel is: " + area1 + "m\u00B2");
        System.out.println("The area of the second parcel is: " + area2 + "m\u00B2");
        System.out.println("The perimeter of the first parcel is: " + perimeter1 + "m");
        System.out.println("The perimeter of the second parcel is: " + perimeter2 + "m");
        System.out.println("The total price of the first parcel would be: " + totalprice1 + "€");
        System.out.println("The total price of the second parcel would be: " + totalprice2 + "€");
        System.out.println("With the budget we have we can build: " + WallMeters + "m" + " of wall");
        System.out.println("With the helping fund we could grass up about: " + aidPerSquareMeter +"€/"+"m\u00B2");
        
     
    }
    
}
