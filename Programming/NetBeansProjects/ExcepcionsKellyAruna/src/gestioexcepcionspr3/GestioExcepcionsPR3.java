package gestioexcepcionspr3;
import java.io.PrintStream;
import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;
/**
 * Programa con un menú que permite elegir entre cuatro ejercicios
 * (juego de adivinar, división con rango, String aleatorio y tablero de ajedrez)
 * y repetirse hasta que el usuario elige "Exit". Todos los ejercicios controlan
 * los errores de entrada con excepciones.
 */
public class GestioExcepcionsPR3 {
// Configura la salida estándar y de error en UTF-8 para mostrar bien los caracteres.
    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }   
    public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
  
int choose =0;
do { System.out.println("""
                   
=== PRINCIPAL MENU===
1. Guess the number
2. Range division
3. String creation
4. Chess                                                                             
5. Exit

Choose an option (number only):
                                
                                                      """);
// Control de errores del menú: si no escribe un número se captura la excepción,
// se limpia el buffer con nextLine() y se vuelve a mostrar el menú.
try{
    choose =s.nextInt();
    s.nextLine();
}catch(InputMismatchException ime){
    System.err.println("Letters are forbidden.");
        s.nextLine();
        continue;
}
    switch(choose){
        case 1:
        // EJERCICIO 1: adivinar un número del 1 al 20. Si escribe texto no cuenta
       // como intento y se sigue pidiendo número.
        Random r = new Random();
        int randomnum = r.nextInt(1,21);
        int numusu = 0;
        int tries =0;
        System.out.println("Try guess the number from 1 to 20:");
          do{
           try{
               numusu=s.nextInt();                
               tries++;
               s.nextLine();
               
            if(numusu<randomnum)
                    System.out.println("The number is bigger, try again.");
            if(numusu>randomnum)
                    System.out.println("The number is smaller, try again.");
            if(numusu==randomnum)
                    System.out.println("Correct! You got it in "+ tries +" tries.");
           }catch(InputMismatchException ie){
                    System.err.println("Only number available.");
                        s.nextLine();
           }                     
            }while(randomnum!=numusu); 
          break;
        
        case 2:
        // EJERCICIO 2: división de enteros entre 0 y 100. Controla texto, división
       // entre 0 y rango (este último con una excepción forzada con throw).     
            try{
                System.out.println("Introduce a number in between 0 and 100.");
                 int num1 = s.nextInt();
                    s.nextLine();
                System.out.println("Introduce another number in between 0 and 100.");
                int num2 = s.nextInt();
                    s.nextLine();
                if(0>num1||num1>100 || 0>num2||num2>100 )throw new IllegalArgumentException("Range has to be in between 0 and 100.");
                int answer = (num1/num2);
                System.out.println("The division is "+answer+".");
            }catch(InputMismatchException ime){
                System.err.println("Letters are forbidden.");
                    s.nextLine();
                    continue;
            }catch(IllegalArgumentException iae){
                System.err.println(iae.getMessage());
            }catch(ArithmeticException ae){
                System.err.println("The division can't be 0.");
            }
            break;
            
        case 3:
         //EJERCICIO 3: String de 5 letras aleatorias (ASCII 97-122) tras una pausa de 3 s.
        // Thread.sleep obliga a capturar InterruptedException. Se controla posición
        // fuera del String y texto en vez de número.    
            System.out.println("Creating String...");
            try{
                Thread.sleep(3000);
            }catch(InterruptedException ie){
                System.err.println("The stoppage has been interrupted.");
            }
            Random t =new Random();
            String text = "";
            for (int rep = 0; rep<5; rep++){
            int randomtext = t.nextInt(97,123);
            char letter = (char) randomtext;
            text= text+letter;
            }
            try {
            System.out.println("Introduce a position from 0 to 4:");
            int pos = s.nextInt();
            s.nextLine();
            System.out.println("The letter is " + text.charAt(pos) + ".");
           }catch (InputMismatchException ime) {
            System.err.println("Only numbers are allowed.");
            s.nextLine();
           }catch (StringIndexOutOfBoundsException sioobe) {
            System.err.println("Position out of the String. It has to be from 0 to 4.");
           }
           break;
            
        case 4:
        // EJERCICIO 4: tablero de ajedrez. Convierte filas y columnas a int y lanza una
       // excepción forzada si el total de fichas es impar.
            System.out.println("We are going to check if the chessboard has an even number of pieces.");
            try{
                System.out.println("Please enter the number of rows:");
                String rows = s.nextLine();
                System.out.println("Please enter the number of columns:");
                String columns = s.nextLine();
                int rowsint = Integer.parseInt(rows);
                int columnsint = Integer.parseInt(columns);
                int total = (rowsint*columnsint);
                if(total%2!=0)throw new IllegalArgumentException("The total number of pieces must be even.");
                System.out.println("The chessboard is valid. Total number of pieces: "+total);
            }catch(NumberFormatException nfe){
                System.err.println("Rows and columns must be whole numbers.");
            }catch(IllegalArgumentException iae){
               System.err.println(iae.getMessage());
            }
            break;
            
        case 5:
            System.out.println("Goodbye!");
            break;
            
        default:
            System.err.println("Invalid number, please try again.");
}
        }while(choose!=5);
        
    }
     
}
