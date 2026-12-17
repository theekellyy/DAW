
import java.io.PrintStream;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author kellyaruna
 */
public class ExString {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static void main(String[] args) {
     
        //EJERCICIOS STRING 
        
     /* 1   String phrase = "I'm learning Java!"; 
        System.out.println(phrase.length());
*/
    /* 2  String phrase ="Java";
        System.out.println(phrase.charAt(0)+" "+phrase.charAt(1)+" "+phrase.charAt(2)+" "+phrase.charAt(3));     
*/
    
 /* 3  String phrase = "James Gosling created Java";
        System.out.println(phrase.replace(" ", ""));
*/
 
  /* 4 String phrase = "www.ceroca.cat";
        System.out.println(phrase.substring(0,6));
        System.out.println(phrase.substring(6,14));
        System.out.println(phrase);
*/
   
   /* 5     String phrase = "Estic treballant amb Strings";
        phrase=phrase.toUpperCase();
        System.out.println(phrase.trim());
    */
   
   /* 6   String phrase1 = "Java";
   String phrase2 = "JavaScript";
   boolean equal =  phrase1.equals(phrase2);
        System.out.println(equal);
        */
   
 /* 7  char letter = 'a';
  char upper = Character.toUpperCase(letter);
        System.out.println(upper);
*/
 
 /* 8   String phrase = "POKEMON";
        System.out.println(phrase);
        System.out.println(phrase.charAt(0)+phrase.charAt(1)+phrase.charAt(2)+phrase.charAt(3)+phrase.charAt(4)+phrase.charAt(5)+phrase.charAt(6));
*/
 
 /* 9 String phrase1 = "princep";
 String phrase2 = "principal";
 String phrase3 = "principi";
 String phrase4 = "primer"; 
 String prin = "prin";
        System.out.println(phrase1.contains(prin));
        System.out.println(phrase2.contains(prin));
        System.out.println(phrase3.contains(prin));
        System.out.println(phrase4.startsWith(prin));
*/
 
 /* 10 String hidden = "perixd qtñlk lxd nut+-*xd rw+-*nxd dtñlkrmen t21rwnd21se de lxd rwn21s?";
        System.out.println("hidden phrase: " + hidden);
        hidden = hidden.replace("xd", "as");
        hidden = hidden.replace("+-*", "ri");
        hidden = hidden.replace("rw", "ma");
        hidden = hidden.replace("per", "¿Sab");
        hidden = hidden.replace("tñlk", "ue");
        hidden = hidden.replace("21", "o");
        System.out.println("resolved phrase: " + hidden);
 */
        
}
   
    
}
