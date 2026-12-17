
import java.util.Scanner;

public class Prueba {

public static void main(String[] args) {

        Scanner s = new Scanner(System.in);
        int menu = 0;
        do{
            System.out.println("Introdueix el exercici que vols revisar (1-4) (0 per sortir):");
            menu = s.nextInt();
            s.nextLine();
            switch (menu){
                case 1->{
                    String[] arr = {"ampolla", "arbre", "boli", "full", "dossier", "fruita", "alfabet"};
                    System.out.println("Introdueix una lletra per a mostrar totes les paraules que començin per aquesta:");
                    String lletra = s.nextLine();
                   
                    for (int i = 0; i < arr.length; i++) {
                        if (arr[i].charAt(0) == lletra.charAt(0)){
                            System.out.println(arr[i]);
                        }
                    }
                   
                }
                case 2->{
                    int[] numeros = {12, 3, 15, 7, 1, 14, 9, 4, 18, 6, 2, 15, 5, 16, 24};
                    int[] numeros2 = new int[15];
                    for (int i = 0; i < numeros.length; i++) {
                        if ((numeros[i] % 3) == 0) {
                            numeros2[i] = 1;
                        }else{
                            numeros2[i] = 0;
                        }
                        if (i != numeros.length-1) {
                          System.out.print(numeros2[i]+ ", ");  
                        }else{
                            System.out.println(numeros2[i]);
                        }
                       
                    }
                }case 3->{
                    int[][] bidi = {{8,6,23,3},{1,2,3,5},{2,3,2,9},{6,4,5,7}};
                    int contador = 0;
                    int contador2 = 0;
                    System.out.println("Introdueix un numero sencer");
                    int numero = s.nextInt();
                    s.nextLine();
                    for (int i = 0; i < bidi.length; i++) {
                        contador = 0;
                        for (int j = 0; j < bidi[i].length; j++) {
                           
                            if (bidi[i][j] > numero){
                                bidi[i][j] = 0;
                                contador++;
                                contador2++;
                            }
                        }
                        System.out.println("Al array " + (bidi.length+1) + " s'han modificat " + contador + " elements.");
                    }
                    System.out.println("En total s'han modificat " + contador2 + " elements en total.");
                }case 4->{
                    String[][] dictionary = {{"Poma","Apple"},{"Finestra","Window"},{"Llibre","Book"},{"Teclat","Keyboard"},{"Aigua","Water"}};
                    int punts = 0;
                    String paraula = "";
                    System.out.println("Introdueix la paraula en anglés d'aquestes en català:");
                    for (int i = 0; i < dictionary.length; i++) {
                        for (int j = 0; j < dictionary[i].length; j++) {
                            if (j == 0) {
                                System.out.print(dictionary[i][j] + " - ");
                            }else{
                                paraula = s.nextLine();
                                if (paraula.equalsIgnoreCase(dictionary[i][j])){
                                    punts = punts + 2;
                                    System.out.println("Has encertat");
                                }else{
                                    System.out.println("Has fallat");
                                }
                            }
                        }
                    }
                    System.out.println("Has tret un " + punts);
                }
            }
        }while(menu > 0); //model x
        
        
    }
  
}
