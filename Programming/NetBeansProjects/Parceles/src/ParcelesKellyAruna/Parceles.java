/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ParcelesKellyAruna;

import java.io.PrintStream;

/**
 *
 * @author kellyaruna
 */
public class Parceles {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static final int PRICE_PARCEL1=29;
    public static final int PRICE_PARCEL2=21;
    public static void main(String[] args) {
        int length1 = 55;
        int width1=30;
        int length2=45;
        int width2=25;
        int area1= length1*width1;
        int area2=length2*width2;
        int perimeter1 = 2*(length1+width1);
        int perimeter2 = 2*(length2+width2);
        int totalprice1 = perimeter1*PRICE_PARCEL1;
        int totalprice2 = perimeter2 * PRICE_PARCEL2;
        
        System.out.println("The area of the first parcel is: " + area1 + "m\u00B2");
        System.out.println("The area of the second parcel is: " + area2 + "m\u00B2");
        System.out.println("The perimeter of the first parcel is: " + perimeter1 + "m");
        System.out.println("The perimeter of the second parcel is: " + perimeter2 + "m");
        System.out.println("The price of the first parcel would cost: " + totalprice1 + "€");
        System.out.println("And the price of the second parcel would cost: " + totalprice2 + "€");
        
   
  
        
        
        
        
        
        
        
        
        
    }
    
}
