package examenapuntesejerciciosetc;

import java.util.Scanner;

public class ExamenApuntesEjerciciosEtc {


    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
// =====================================================================
// APUNTS RA3 - CONDICIONALS, BUCLES I EXCEPCIONS (JAVA)
// =====================================================================
// INDEX:  0 Plantilla | 1 Scanner | 2 If | 3 Switch | 4 Ternari
//         5 Bucles | 6 String i char | 7 Excepcions | 8 Errors tipics
//         9 Solucions model dels 9 exercicis
// =====================================================================


// =====================================================================
// 0. PLANTILLA BASE (copiar i començar)
// =====================================================================
// import java.util.Scanner;
// import java.util.InputMismatchException;   // nomes si el captures
//
// public class Main {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         // codi
//     }
// }
// TRUC NetBeans: si surt un import en vermell -> Alt+Shift+I (arregla imports)
// TRUC NetBeans: Alt+Shift+F = formatar el codi (sagnat)
// TRUC: System.out.println("x") = amb salt de linia | System.out.print("x") = sense salt
// TRUC: sout + TAB = escriu System.out.println()


// =====================================================================
// 1. SCANNER (LLEGIR DADES)
// =====================================================================
// int n = sc.nextInt();          // enter
// double d = sc.nextDouble();    // decimal (depen de la regio: coma o punt)
// String s = sc.nextLine();      // linia sencera (text amb espais)
// char c = sc.nextLine().charAt(0);   // llegir un char: llegim String i agafem la posicio 0
//
// !!! PROBLEMA DEL BUFFER (el mes tipic) !!!
// Despres de nextInt() / nextDouble() queda l'ENTER al buffer.
// Si despres fas nextLine() et llegira "" (buit).
// SOLUCIO: despres de cada nextInt()/nextDouble() posar:  sc.nextLine();
//     int n = sc.nextInt();
//     sc.nextLine();                // <- neteja el buffer
//     String nom = sc.nextLine();   // ara si funciona
// Si llegeixes TOT amb nextLine() no hi ha problema (i despres Integer.parseInt).


// =====================================================================
// 2. CONDICIONALS: IF / ELSE IF / ELSE
// =====================================================================
// Operadors comparacio:  <  >  <=  >=  ==  !=
// Operadors logics:  &&  (I, es compleixen les dues)
//                    ||  (O, n'hi ha prou amb una)
//                    !   (NO, nega)
//
// if (condicio) {
//     // si es true
// } else if (altra condicio) {
//     // si la anterior false i aquesta true
// } else {
//     // si cap es compleix
// }
//
// !!! STRINGS: MAI amb ==, sempre amb .equals() !!!
//     if (op.equals("Arxiu"))              // distingeix majuscules
//     if (op.equalsIgnoreCase("arxiu"))    // ignora majuscules/minuscules
// !!! CHAR: es poden comparar amb ==  ->  if (c == 'a')   (cometes SIMPLES)
// !!! String -> cometes dobles "a" | char -> cometes simples 'a'
//
// Parell/senar:       n % 2 == 0   (parell)
// Multiple de X:      n % X == 0
// Entre 50 i 100:     n >= 50 && n <= 100    (NO es pot escriure 50 <= n <= 100)
// Ordre de if/else if: es el que cal posar el mes restrictiu primer (ex. nota 10 abans de >9)


// =====================================================================
// 3. SWITCH
// =====================================================================
// Serveix per int, char, String (NO per double). Es fa servir per MENUS.
//
// --- Switch classic (NECESSITA break, si no "cau" al cas seguent) ---
// switch (opcio) {
//     case 1:
//         System.out.println("cas 1");
//         break;
//     case 2:
//         System.out.println("cas 2");
//         break;
//     default:
//         System.out.println("Error");
//         break;
// }
//
// --- Switch amb fletxa (rule switch, NO necessita break) ---
// switch (opcio) {
//     case 1 -> System.out.println("cas 1");
//     case 2 -> { System.out.println("cas 2"); System.out.println("mes codi"); }
//     default -> System.out.println("Error");
// }
//
// --- Varis valors en un cas ---
// case 'a', 'e', 'i', 'o', 'u' -> System.out.println("vocal");       // amb fletxa
// case 12: case 1: case 2: ...  (classic: casos seguits sense break)
//
// --- Switch amb char / String ---
// switch (opcio) {                        // opcio es char
//     case 'a' -> ...
//     case 'z' -> ...
// }
// switch (mida) {                         // mida es String
//     case "petita" -> ...
// }
// TRUC: al llegir un char/String per a menu, passa'l a minuscula: opcio = Character.toLowerCase(opcio)


// =====================================================================
// 4. EXPRESSIO TERNARIA (if-else en una linia)
// =====================================================================
// condicio ? valorSiCert : valorSiFals;
// String r = (edat >= 18) ? "Major" : "Menor";
// int max = (a > b) ? a : b;
// String pp = (n % 2 == 0) ? "Parell" : "Senar";
// Encadenada: String e = (edat < 12) ? "Nen" : (edat < 18) ? "Adolescent" : "Adult";
// double preuFinal = (preu > 50) ? preu * 0.9 : preu;


// =====================================================================
// 5. BUCLES
// =====================================================================
// COM TRIAR:
//   FOR      -> sé QUANTES vegades (1 a 100, abecedari, piramide...) abecedari en ASCII del 97 al 122
//   WHILE    -> NO sé quantes, i pot ser que no s'executi cap cop (fins que sigui negatiu...)
//   DO-WHILE -> NO sé quantes, pero com a MINIM UNA vegada (menus, demanar dades i validar)
//
// --- FOR ---
// for (int i = 0; i < 10; i++) {      // i = 0..9
//     System.out.println(i);
// }
// for (int i = 100; i >= 1; i--)      // comptar enrere
// for (int i = 5; i < 500; i += 5)    // de 5 en 5
// for (char c = 'a'; c <= 'z'; c++)   // abecedari (el for tambe va amb char!)
// Si la i es declara dins el for, nomes existeix dins del for.
//
// --- WHILE (comprova ABANS) ---
// int i = 0;
// while (i < 10) {
//     i++;                // no oblidar-ho -> bucle infinit!
// }
//
// --- DO-WHILE (comprova DESPRES, s'executa minim 1 cop) ---
// int opcio;                // s'ha de declarar FORA del do per poder-la usar al while
// do {
//     // demanar opcio...
// } while (opcio != 4);     // <- PUNT I COMA al final!
//
// --- TIPUS DE VARIABLES DE CONTROL ---
// COMPTADOR:   i++  (suma sempre el mateix)
// ACUMULADOR:  suma += num;  total += preu * quantitat;  (suma quantitats diferents)
// SEMAFOR/BANDERA (boolean): boolean seguir = true; while (seguir) { ... seguir = false; }
//
// --- BREAK i CONTINUE ---
// break;     -> surt del bucle completament
// continue;  -> salta a la seguent iteracio
//
// --- PATRONS TIPICS ---
// * Suma fins a 0:   do { n = sc.nextInt(); suma += n; } while (n != 0);
// * Mitjana:         suma / 5.0   (posa .0 o (double) per no fer divisio entera!)
// * Maxim:           int max = Integer.MIN_VALUE;  if (n > max) max = n;
// * Comptar:         int cont = 0; if (condicio) cont++;
// * Salt de linia cada X:  if (i % 100 == 0) System.out.println();
// * Piramide (bucle dins de bucle):
//      for (int i = 1; i <= n; i++) {          // files
//          for (int j = 1; j <= i; j++) {      // columnes de la fila
//              System.out.print(j + " ");
//          }
//          System.out.println();               // salt de linia al acabar la fila
//      }
// * Taula de multiplicar:  System.out.println(n + " x " + i + " = " + (n * i));
// * Maxim d'intents:  int intents = 0; boolean encertat = false;
//                     while (intents < 3 && !encertat) { ... intents++; }
// * MENU amb do-while + switch: veure apartat 9, exercici 4.
// !!! Divisio entera: 5 / 2 = 2 (int/int dona int). Per decimals: 5 / 2.0 = 2.5


// =====================================================================
// 6. STRING I CHAR (molt important als exercicis)
// =====================================================================
// String p = "correu";
// p.length()            -> 6   (nombre de caracters)
// p.charAt(0)           -> 'c' (primer char; l'ultim es p.length()-1)
// p.equals("x")         -> compara contingut      p.equalsIgnoreCase("X")
// p.toUpperCase()  p.toLowerCase()    p.substring(1, 3)   p.contains("or")   p.isEmpty()
// p.trim()              -> treu espais del principi i final
//
// RECORRER UN STRING:
//   for (int i = 0; i < p.length(); i++) {
//       char c = p.charAt(i);
//   }
//
// METODES DE Character (reben un char, retornen boolean):
//   Character.isLetter(c)      -> es lletra?
//   Character.isDigit(c)       -> es digit (0-9)?
//   Character.isUpperCase(c)   -> es majuscula?
//   Character.isLowerCase(c)   -> es minuscula?
//   Character.toLowerCase(c)   -> retorna el char en minuscula
//   Character.toUpperCase(c)
//
// LLETRES CONSECUTIVES IGUALS (ex. 7):  recorrer fins length()-1 i comparar amb la seguent
//   for (int i = 0; i < p.length() - 1; i++) {
//       if (p.charAt(i) == p.charAt(i + 1)) { trobat = true; }
//   }
//   (si arribes fins length() i mires i+1 -> StringIndexOutOfBoundsException)
//
// CONVERTIR String -> numero (pot fallar amb NumberFormatException):
//   int n = Integer.parseInt("9");    double d = Double.parseDouble("10.3");
// Concatenar: "Has introduit " + n    (el + amb String uneix text)


// =====================================================================
// 7. EXCEPCIONS
// =====================================================================
// QUÈ ÉS: un error que apareix MENTRE s'executa el programa i el para (surt text vermell).
// Si el controlem amb try/catch el programa NO es para i podem mostrar un missatge.
//
// --- ESTRUCTURA ---
// try {
//     // codi que pot fallar
// } catch (TipusExcepcio e) {
//     // que fem si falla
// } finally {
//     // (opcional) s'executa SEMPRE, hagi fallat o no
// }
//
// --- EXCEPCIONS QUE ES DEMANEN ---
// InputMismatchException       -> sc.nextInt()/nextDouble() i l'usuari escriu una lletra   (import java.util.InputMismatchException)
// NumberFormatException        -> Integer.parseInt("abc")
// ArithmeticException          -> divisio ENTERA entre 0  (5 / 0). Amb decimals NO falla (dona Infinity)
// StringIndexOutOfBoundsException -> charAt() amb posicio que no existeix (o String buit)
// NullPointerException         -> usar un String que val null
// ArrayIndexOutOfBoundsException -> posicio d'array que no existeix
// IllegalArgumentException     -> la fem servir NOSALTRES amb throw (valors no valids)
//
// --- LLEGIR ERROR (text vermell) ---
//   Exception in thread "main" java.util.InputMismatchException   <- TIPUS d'excepcio
//        at ...Main.main(Main.java:21)                            <- ARXIU i LINIA de l'error (la de "Main")
//
// --- ELS DOS TIPUS ---
// RuntimeException (NullPointer, ArrayIndex..., Arithmetic, NumberFormat, IllegalArgument): culpa del programador/usuari, no obliga a captura.
// No RuntimeException (IOException, FileNotFound...): externes, Java OBLIGA a tractar-les.
//
// --- ORDRE DELS CATCH: de MES ESPECIFIC a MES GENERIC ---
//   catch (NullPointerException e) {...}    // primer l'especific
//   catch (RuntimeException e) {...}        // despres el generic
//   (Al reves dona error de compilacio.) "Exception" captura tot, posar-la l'ultima.
//
// --- MULTI-CATCH (mateix codi per a diverses excepcions, separat amb |) ---
//   catch (InputMismatchException | ArithmeticException e) { System.out.println("Error"); }
//
// --- FORÇAR EXCEPCIO (throw) ---
//   if (edat < 0) {
//       throw new IllegalArgumentException("Edat incorrecta");
//   }
//   i recollir-la amb catch + e.getMessage() per mostrar el missatge:
//   catch (IllegalArgumentException e) { System.out.println(e.getMessage()); }
//   (el throw ha d'estar DINS del try perque el catch la reculli)
//
// --- EXCEPCIO PERSONALITZADA (si demana "excepcio personalitzada") ---
//   A) Facil: throw new IllegalArgumentException("missatge");   <- normalment val
//   B) Propia: crear una classe FORA del main (a sota de la classe principal, mateix fitxer):
//        class MevaExcepcio extends RuntimeException {
//            public MevaExcepcio(String missatge) { super(missatge); }
//        }
//      i usar-la:  throw new MevaExcepcio("No es una lletra");
//                  catch (MevaExcepcio e) { System.out.println(e.getMessage()); }
//
// !!! IMPORTANT AMB BUCLES + InputMismatchException !!!
// Si nextInt() falla, la lletra QUEDA al buffer i el bucle es repeteix infinitament.
// SOLUCIO: dins del catch, buidar el buffer amb  sc.nextLine();
//     while (!correcte) {
//         try {
//             n = sc.nextInt();
//             sc.nextLine();
//             correcte = true;
//         } catch (InputMismatchException e) {
//             System.out.println("Introdueix un numero");
//             sc.nextLine();      // <- NETEJA la lletra
//         }
//     }
// Alternativa mes segura: llegir amb nextLine() i Integer.parseInt() + catch NumberFormatException.
//
// DIVISIO ENTRE 0 (ex. caramels / amics):
//   try { int res = caramels / amics; }
//   catch (ArithmeticException e) { System.out.println("Error: No es poden repartir caramels entre 0 amics!"); }
//   catch (InputMismatchException e) { System.out.println("Error: Nomes pots introduir numeros enters!"); }


// =====================================================================
// 8. ERRORS TIPICS (REVISAR ABANS DE LLIURAR)
// =====================================================================
// [ ] Strings comparats amb == (ha de ser .equals)
// [ ] Oblidar sc.nextLine() despres de nextInt()
// [ ] Oblidar l'increment (i++) -> bucle infinit
// [ ] ; despres del if/for/while:  if (x > 3); {  <- MAL (el bloc s'executa sempre)
// [ ] do { } while (cond);  -> falta el ; final
// [ ] Variable declarada dins del do/for i usada fora -> declarar-la ABANS
// [ ] Divisio entera quan volies decimals (usa 2.0 o (double))
// [ ] char amb cometes dobles ("a") o String amb simples ('hola')
// [ ] 50 < n < 100 mal escrit -> n > 50 && n < 100
// [ ] charAt(i+1) passant-te del final
// [ ] Catch generic abans de l'especific
// [ ] Falta import (Alt+Shift+I)
// [ ] Missatges: copiar EXACTAMENT el text que demana l'enunciat
// ESTRATEGIA EXAMEN: 1) llegeix els 3 enunciats, comença pel mes facil.
// 2) primer fes que funcioni amb dades bones, despres controla errors.
// 3) prova SEMPRE amb una lletra, un 0 i un negatiu. 4) Si no surt, deixa-ho a mitges i passa al seguent.


// =====================================================================
// 9. SOLUCIONS MODEL DELS 9 EXERCICIS DE PREPARACIO
// =====================================================================

// ---------- EX 1: Menu Arxiu/Buscar/Esborrar amb if ----------
//   System.out.println("Arxiu / Buscar / Esborrar");
//   String op = sc.nextLine();
//   if (op.equalsIgnoreCase("Arxiu")) {
//       System.out.println("Has triat Arxiu");
//   } else if (op.equalsIgnoreCase("Buscar")) {
//       System.out.println("Has triat Buscar");
//   } else if (op.equalsIgnoreCase("Esborrar")) {
//       System.out.println("Has triat Esborrar");
//   } else {
//       System.out.println("Opcio incorrecta");
//   }

// ---------- EX 2: Es vocal? (captura si no es lletra) ----------
//   try {
//       System.out.println("Introdueix una lletra:");
//       String s = sc.nextLine();
//       if (s.length() != 1 || !Character.isLetter(s.charAt(0))) {
//           throw new IllegalArgumentException("Error: no es una lletra");
//       }
//       char c = Character.toLowerCase(s.charAt(0));
//       if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
//           System.out.println("Es vocal");
//       } else {
//           System.out.println("No es vocal");
//       }
//   } catch (IllegalArgumentException e) {
//       System.out.println(e.getMessage());
//   }

// ---------- EX 3: Multiples de 5 menors de 500, salt de linia cada 100 ----------
//   for (int i = 5; i < 500; i += 5) {
//       System.out.print(i + " ");
//       if (i % 100 == 0) {
//           System.out.println();
//       }
//   }

// ---------- EX 4: Menu triangles (a, b, c, z) amb switch + do-while ----------
//   String opcio;
//   do {
//       System.out.println("a. Equilater  b. Isosceles  c. Escale  z. Sortir");
//       opcio = sc.nextLine().toLowerCase();
//       switch (opcio) {
//           case "a" -> {
//               System.out.println("Valor del costat:");
//               double c = sc.nextDouble(); sc.nextLine();
//               System.out.println("Perimetre: " + (3 * c));
//           }
//           case "b" -> {
//               System.out.println("Costat diferent:");
//               double d = sc.nextDouble(); sc.nextLine();
//               System.out.println("Valor dels costats iguals:");
//               double i = sc.nextDouble(); sc.nextLine();
//               System.out.println("Perimetre: " + (d + 2 * i));
//           }
//           case "c" -> {
//               System.out.println("Costats 1, 2 i 3:");
//               double x = sc.nextDouble();
//               double y = sc.nextDouble();
//               double z = sc.nextDouble(); sc.nextLine();
//               System.out.println("Perimetre: " + (x + y + z));
//           }
//           case "z" -> System.out.println("Sortint...");
//           default -> System.out.println("Opcio incorrecta");
//       }
//   } while (!opcio.equals("z"));

// ---------- EX 5: Abecedari amb for ----------
//   for (char c = 'a'; c <= 'z'; c++) {
//       System.out.print(c + " ");
//   }

// ---------- EX 6: Lletres p,r,o,g correcta / s atura / altra incorrecta / no lletra = excepcio ----------
//   boolean seguir = true;
//   while (seguir) {
//       try {
//           System.out.println("Introdueix una lletra:");
//           String s = sc.nextLine();
//           if (s.isEmpty() || !Character.isLetter(s.charAt(0))) {
//               throw new IllegalArgumentException("Error: no es una lletra");
//           }
//           char l = Character.toLowerCase(s.charAt(0));
//           if (l == 's') {
//               seguir = false;
//           } else if (l == 'p' || l == 'r' || l == 'o' || l == 'g') {
//               System.out.println("Lletra correcta");
//           } else {
//               System.out.println("Lletra incorrecta");
//           }
//       } catch (IllegalArgumentException e) {
//           System.out.println(e.getMessage());
//       }
//   }

// ---------- EX 7: Paraula (>=3 lletres, si no excepcio) + lletres dobles ----------
//   try {
//       System.out.println("Introdueix una paraula:");
//       String p = sc.nextLine();
//       if (p.length() < 3) {
//           throw new IllegalArgumentException("La paraula ha de tenir 3 caracters com a minim");
//       }
//       boolean dobles = false;
//       for (int i = 0; i < p.length() - 1; i++) {
//           if (p.charAt(i) == p.charAt(i + 1)) {
//               dobles = true;
//           }
//       }
//       if (dobles) System.out.println("S'han trobat lletres dobles");
//       else System.out.println("No hi ha lletres dobles");
//   } catch (IllegalArgumentException e) {
//       System.out.println(e.getMessage());
//   }

// ---------- EX 8: Codi d'empleat (1 majuscula + 4 digits), repetir fins que sigui correcte ----------
//   boolean correcte = false;
//   while (!correcte) {
//       try {
//           System.out.println("Introdueix el codi (5 caracters):");
//           String codi = sc.nextLine();
//           if (codi.length() != 5) {
//               throw new IllegalArgumentException("El codi ha de tenir exactament 5 caracters");
//           }
//           if (!Character.isUpperCase(codi.charAt(0))) {
//               System.out.println("El primer caracter ha de ser una lletra majuscula");
//           } else {
//               boolean digits = true;
//               for (int i = 1; i < 5; i++) {
//                   if (!Character.isDigit(codi.charAt(i))) {
//                       digits = false;
//                   }
//               }
//               if (!digits) {
//                   System.out.println("Els 4 ultims caracters han de ser digits");
//               } else {
//                   System.out.println("Codi acceptat");
//                   correcte = true;
//               }
//           }
//       } catch (IllegalArgumentException e) {
//           System.out.println(e.getMessage());
//       }
//   }

// ---------- EX 9: Piramide de numeros (excepcio si negatiu, captura si no es numero) ----------
//   try {
//       System.out.println("Introdueix un numero positiu:");
//       int n = sc.nextInt();
//       sc.nextLine();
//       if (n < 0) {
//           throw new IllegalArgumentException("El numero no pot ser negatiu");
//       }
//       for (int i = 1; i <= n; i++) {
//           for (int j = 1; j <= i; j++) {
//               System.out.print(j + " ");
//           }
//           System.out.println();
//       }
//   } catch (InputMismatchException e) {
//       System.out.println("Error: no has introduit un numero");
//   } catch (IllegalArgumentException e) {
//       System.out.println(e.getMessage());
//   }

// =====================================================================
// FI DELS APUNTS - molta sort!
// =====================================================================   

        System.out.println("Introduce ur age");
        int age = s.nextInt();
        if (age>=18);{
            System.out.println("Entry");
    } 
        System.out.println("No entry");
    }
    
}
