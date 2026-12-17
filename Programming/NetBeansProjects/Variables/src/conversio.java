
import java.io.PrintStream;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author kellyaruna
 */
public class conversio {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static void main(String[] args) {
    
        
       /* int num1 = 17;
        int num2 = 11;
        double res = (double)num1/(double)num2; //se pone el camnio que queremos hacer delante de la variable y lo hace
        System.out.println(" answer: "  + res);
        */
       
       int totalkm = 500;
       int totalhours1 = 6;
       int totalhours2 = 7;
       double resolt1= (double)totalkm/(double)totalhours1;
       double resolt2 = (double)totalkm/(double)totalhours2;
              System.out.println("First car drove at a speed of: " + resolt1 +" Km/h");
              System.out.println("Second car drove at a speed of: " + resolt2 +" Km/h");
              
              
              
              
    }
  
    
}
