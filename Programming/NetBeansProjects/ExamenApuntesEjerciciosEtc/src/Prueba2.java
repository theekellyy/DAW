import java.util.Scanner;
import java.util.concurrent.TimeUnit;

public class Prueba2 {


    public static void main(String[] args) {

        boolean c1 = true; //D
        String nu = "";
        Scanner s = new Scanner(System.in);
        do {
            System.out.print("Benvingut/da, introdueix el teu nom: ");
            nu = s.nextLine();
            System.out.print("Estàs segur? No podràs cambiar el teu nom [s/n] ");
            char resp = s.next().charAt(0);
            s.nextLine();
            if (resp == 's' || resp == 'S') {
                c1 = false;
            } else if (resp == 'n' || resp == 'N') {
                System.out.println("No passa res");
            } else {
                System.err.println("Opció incorrecta, benvinguda a l'easter egg");
            }

        } while (c1);
        try { // No tinguis pressa amb aquest exàmen (o si la tens possa un 10 i acabaràs abans), si ho corregeixes fer-ho amb paciencia
            TimeUnit.SECONDS.sleep(1);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        String Verde = "\u001B[32m";
        String R = "\u001B[0m";
        String mu = Verde + nu + R;
        c1 = true;
        while (c1) {
            System.out.println("""
                               Introdueix a quina activitat vols anar %1$s:
                               
                               [ 1 ] Activitat 1
                               [ 2 ] Activitat 2
                               [ 3 ] Activitat 3
                               [ 4 ] Activitat 4""".formatted(mu));

            int act = 0;
            try {
                act = s.nextInt();
                s.nextLine();
                switch (act) {
                    case 1 -> {
                        int[] num = {12, 3, 15, 7, 1, 14, 9, 4, 11, 6, 2, 13, 5, 8, 10};
                        boolean[] parell = new boolean[num.length]; // Així seguira funcionant si poses més nombres :D
                        for (int i = 0; i < num.length; i++) {
                            if (num[i] % 2 == 0) {
                                parell[i] = true;
                            } else {
                                parell[i] = false;
                            }
                        }
                        System.out.println("El resultat final és:");
                        for (int i = 0; i < 10; i++) {
                            System.out.println("El nombre en la psició " + i + " que te un valor de " + num[i] + " es parell???\n" + parell[i]);
                        }
                    }
                    case 2 -> {
                        String[] per = {"princep", "princesa", "poma", "casa", "compra", "pintura", "televisió"}; // Em recorda moltísim a una pràctica de clase onn habiem de cercar les paraules que comenáben per prin, que vas possar principat com a exemple
                        char aux = 'a'; // m'ha fet il·lusió possar-li aquest nom
                        System.out.println("Les paraules que comencen per P són:");
                        for (int i = 0; i < per.length; i++) {
                            aux = per[i].charAt(0);
                            aux = Character.toLowerCase(aux);
                            if (aux == 'p') {
                                System.out.print(per[i] + " ");
                            }
                        }
                    }
                    case 3 -> {
                        String[][] persona = {
                            {"nom", "Paula"},
                            {" cognom", "Gómez"}, // Quina casualitat, no?
                            {"edat", "22"},
                            {"telefon", "654789098"},
                            {"email", "paula@gmai.com"}
                        };
                        boolean encontrado = false;
                        System.out.print("Introdueix el valor que vols consultar " + mu + ": ");
                        nu = s.nextLine();
                        for (int i = 0; i < persona.length; i++) {
                            if (persona[i][0].equalsIgnoreCase(nu)) {
                                encontrado = true;
                                System.out.println(persona[i][1]);
                            }
                        }
                        if (!encontrado) {
                            System.err.println("Error, no s'ha trobat el valor que cercaves " + mu);
                        }
                    }
                    case 4 -> {
                       
                        char[][] lletres = {
                            {'a', 'b', 'i'},
                            {'i', 'a', 'u'},
                            {'g', 'h', 'i'}
                        };
                        System.out.println("Els valors de l'Array són");
                        for (int i = 0; i < lletres.length; i++) {

                            for (int j = 0; j < lletres[i].length; j++) {
                                System.out.println(lletres[i][j] + " ");
                            }
                        }
                        System.out.println("Inserta una lletra " + mu + ": ");
                        char aux = s.next().charAt(0);
                        s.nextLine();
                        System.out.println("Perfecte, el String abans del cambi és així; ");
                        for (int i = 0; i < lletres.length; i++) {

                            for (int j = 0; j < lletres[i].length; j++) {
                                System.out.println(lletres[i][j] + " ");
                            }
                        }
                        System.out.println("Resultat final: ");
                        for (int i = 0; i < lletres.length; i++) {

                            for (int j = 0; j < lletres[i].length; j++) {
                                if (lletres[i][j] == aux) {
                                    lletres[i][j] = '?';
                                }
                                System.out.println(lletres[i][j] + " ");
                            }
                        }
                    }
                    default ->
                        c1 = false;
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("No em petis així l'exàmen :c Saps que? ara no vull correcció");
                c1 = false; 
            }
        }
       
    }

}