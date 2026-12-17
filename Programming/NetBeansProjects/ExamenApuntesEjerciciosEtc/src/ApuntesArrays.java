
public class ApuntesArrays {


public static void main(String[] args) {

// =====================================================================
// APUNTES RA6 - ARRAYS UNIDIMENSIONALES Y BIDIMENSIONALES (JAVA)
// =====================================================================
// INDICE:  
//          R Radar: que suele caer (LEER PRIMERO)
//          0 Plantilla | 0B PLANTILLA DE EXAMEN (1D y 2D, doble for)
//          1 Array unidimensional: crear y acceder
//          2 Recorrer y patrones tipicos (1D) | 2B Patrones extra 1D
//          3 Ordenar | 4 Array bidimensional: crear y acceder
//          5 Recorrer y patrones tipicos (2D) | 5B Patrones extra 2D
//          6 Arrays de char y String | 6B Utilidades: Random, Character, leer char
//          7 Errores tipicos | 8 Soluciones modelo (Uni1-8, UniExtra, Multi1-7)
//          8B Ejercicios de preparacion del examen (1-13) con solucion
//          9 Trucos para la practica "Escapa si pots!" (mapa 2D)
// =====================================================================


// =====================================================================
// RADAR: QUE SUELE CAER EN EL EXAMEN (patrones de los ejercicios de preparacion)
// =====================================================================
// La profe dice que los ejercicios de practica son MAS DIFICILES que los del examen.
// Analizando los 13 ejercicios extra, las diapositivas (Uni/Multi) y la practica
// "Escapa si pots!", TODO se reduce a estos patrones (entre parentesis donde salen):
//
//  1. ACUMULADOR sobre un array: suma, media, maximo, minimo     (Uni3/4, Prep 1, 2, 3)
//  2. CONTADOR con condicion: cuantos cumplen algo               (Uni2, Prep 2, 9, 10, 11)
//  3. BUSCAR con boolean (existe o no) o guardar la posicion     (Uni6, Prep 5, 10, 12)
//  4. DOS ARRAYS EN PARALELO (misma posicion = mismo dato)       (Prep 3 pesos, Prep 12 test)
//  5. FILTRAR por primera letra o por tipo de char               (Prep 4 charAt(0), Prep 11 Character.isXxx)
//  6. DESPLAZAR / ROTAR los elementos del array                  (Prep 6)
//  7. SEPARAR un numero en cifras y comparar extremos (capicua)  (Prep 7)
//  8. ORDENAR con Arrays.sort y usar primero / ultimo            (Uni7/8, Prep 1 version Sort)
//  9. 2D: doble for + maximo/minimo con fila y columna           (Prep 8)
// 10. 2D: contar paredes / caminos / total del MAPA              (Prep 9 = mapa de la practica)
// 11. 2D: pedir un char al usuario y buscarlo o contarlo         (Prep 10, Multi6)
// 12. 2D: comprobar una propiedad con bandera (matriz identidad) (Prep 13)
// 13. Valores ALEATORIOS con Random                              (Prep 2, Prep 13, monstruo del juego)
//
// COMO ATACAR CUALQUIER EJERCICIO (3 preguntas antes de escribir):
//   a) Que recorro? (1D = un for, 2D = dos for)
//   b) Que guardo mientras recorro? (acumulador / contador / bandera / max / min)
//   c) Que imprimo al terminar y con que mensaje exacto?
//
// Todos los ejercicios con solucion estan en la seccion 8B. Los "patrones extra"
// que no estaban en las diapositivas estan en 2B (1D), 5B (2D) y 6B (utilidades).


// =====================================================================
// 0. PLANTILLA BASE (copiar y empezar)
// =====================================================================
// import java.util.Scanner;
// import java.util.Arrays;                    // solo si usas Arrays.sort(...)
// import java.util.InputMismatchException;    // solo si lo capturas
//
// public class Main {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         // codigo
//     }
// }
// TRUCO NetBeans: si un import sale en rojo -> Alt+Shift+I (arregla imports)
// TRUCO NetBeans: Alt+Shift+F = formatear el codigo (sangrado)
// TRUCO: sout + TAB = escribe System.out.println()
// TRUCO: println = con salto de linea | print = sin salto de linea
// RECUERDA (buffer): despues de nextInt()/nextDouble() poner sc.nextLine();
//     int n = sc.nextInt();
//     sc.nextLine();          // <- limpia el ENTER que queda en el buffer
//     double d = sc.nextDouble();   // en Espana el decimal se escribe con COMA (8,1)


// =====================================================================
// 0B. PLANTILLA DE EXAMEN PARA COPIAR (esqueleto de 1D y 2D)
// =====================================================================
// Copia esto al empezar, borra lo que no uses y rellena el interior de los for.
//
// import java.util.Scanner;
// import java.util.Arrays;      // solo si usas Arrays.sort
// import java.util.Random;      // solo si hay numeros aleatorios
//
// public class Main {
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         Random r = new Random();
//
//         // ---------- ARRAY 1D: UN for ----------
//         int[] arr = {1, 2, 3};                           // o: new int[5]
//         for (int i = 0; i < arr.length; i++) {
//             // aqui trabajas con arr[i]
//         }
//
//         // ---------- ARRAY 2D: DOS for (uno dentro de otro) ----------
//         int[][] mat = {{1, 2, 3}, {4, 5, 6}};            // 2 filas, 3 columnas
//         for (int i = 0; i < mat.length; i++) {           // for de FUERA: recorre las FILAS
//             for (int j = 0; j < mat[i].length; j++) {    // for de DENTRO: recorre las COLUMNAS de la fila i
//                 // aqui trabajas con mat[i][j]
//             }
//             System.out.println();    // SOLO si imprimes la tabla: salto de linea al acabar cada fila
//         }
//     }
// }
//
// COMO ACORDARSE DEL DOBLE for (3 pasos, siempre igual):
//   1) Escribe el for de fuera:   for (int i = 0; i < mat.length; i++)
//        i = fila  ->  "cuantas filas hay?"  ->  mat.length
//   2) Dentro, escribe el for de dentro:   for (int j = 0; j < mat[i].length; j++)
//        j = columna  ->  "cuantas columnas tiene ESTA fila?"  ->  mat[i].length
//   3) En el centro, el elemento es SIEMPRE  mat[i][j]   (primero la fila, despues la columna)
//   Regla para no liarse:  la i va antes que la j en el abecedario, y la fila va antes que la columna:
//   [i][j] = [fila][columna].
//   Y piensa en un reloj: la "i" (manecilla lenta) va fila a fila; la "j" (rapida) da toda la vuelta
//   de columnas por cada fila.
//
// QUE PONGO EN EL CENTRO SEGUN LO QUE PIDA EL ENUNCIADO (1D usa arr[i], 2D usa mat[i][j]):
//   "suma / media"       -> antes de los for:  int suma = 0;      dentro:  suma += mat[i][j];
//   "cuantos hay de..."  -> antes:  int cont = 0;                 dentro:  if (condicion) { cont++; }
//   "maximo (o minimo)"  -> antes:  int max = mat[0][0];          dentro:  if (mat[i][j] > max) { max = mat[i][j]; }
//   "esta o no esta"     -> antes:  boolean trobat = false;       dentro:  if (mat[i][j] == x) { trobat = true; }
//   "en que posicion"    -> dentro del if:  fila = i;  columna = j;
//   "mostrar todo"       -> dentro:  System.out.print(mat[i][j] + " ");   y el println() despues del for de j
//   "rellenar"           -> dentro:  mat[i][j] = ...;   (nextInt() del teclado, o r.nextInt(0, 2))
//   DESPUES de los for:  los System.out.println con el resultado (media = suma / (double) cont)
//
// TIPS RAPIDOS:
//   - Si el array lo crea el usuario con tamano variable:  int[][] mat = new int[files][columnes];
//   - Si solo te piden UNA fila:   un solo for con j y la fila fija:   mat[1][j]
//   - Si solo te piden UNA columna: un solo for con i y la columna fija: mat[i][0]
//   - Si te sale ArrayIndexOutOfBoundsException: casi seguro es <= en vez de <, o i y j cambiadas.


// =====================================================================
// 1. ARRAY UNIDIMENSIONAL: CREAR Y ACCEDER
// =====================================================================
// QUE ES: una estructura que guarda VARIOS datos del MISMO TIPO.
//   Variable  = un cajon:   int i = 3;
//   Array     = una comoda con varios cajones, todos del mismo tipo.
//   Cada cajon tiene un NUMERO (indice) y los indices EMPIEZAN SIEMPRE EN 0.
//   Un array de 4 posiciones tiene indices 0, 1, 2, 3  (NO existe el 4).
//   El tamano se fija al crearlo y NO se puede cambiar despues.
//
// --- CASO 1: SE LOS DATOS desde el principio (con llaves) ---
//   int[] arr = {3, 7, 1, 2};              // 4 posiciones
//   double[] notas = {3, 5.5, 2, 10};
//   char[] letras = {'a', 'b', 'c'};
//   String[] nombres = {"Ana", "Pau"};
//
// --- CASO 2: SOLO SE CUANTAS POSICIONES (con new) ---
//   int[] arr = new int[5];                // 5 posiciones (indices 0 a 4), vacias
//   arr[0] = 1;                            // despues se rellena posicion a posicion
//   arr[1] = 2;
//   VALORES POR DEFECTO de un array creado con new (antes de rellenarlo):
//      int -> 0 | double -> 0.0 | boolean -> false | char -> caracter vacio | String -> null
//
// --- ACCEDER, LEER Y MODIFICAR ---
//   arr[0]                 -> primer elemento
//   arr[2] = 10;           -> modifica la posicion 2
//   System.out.println(arr[3]);
//
// --- TAMANO: length (SIN parentesis en los arrays) ---
//   int mida = arr.length;                 // arr = {3,7,1,2} -> 4
//   Ultimo elemento:  arr[arr.length - 1]  // sirve aunque no sepas cuantos hay
//   Indices validos:  de 0 a arr.length - 1
//
// !!! arr.length (array, sin parentesis)  |  texto.length() (String, CON parentesis) !!!
// !!! Pedir una posicion que no existe -> ArrayIndexOutOfBoundsException !!!
//     int[] arr = {3, 7, 1, 2};   arr[4]  <- ERROR (el ultimo es el 3)


// =====================================================================
// 2. RECORRER Y PATRONES TIPICOS (1D)
// =====================================================================
// RECORRER = un for desde la posicion 0 hasta la ultima (arr.length - 1):
//   for (int i = 0; i < arr.length; i++) {
//       System.out.println(arr[i]);       // i es el NUMERO de cajon, arr[i] es su CONTENIDO
//   }
//   (la condicion es  i < arr.length  y NUNCA  i <= arr.length)
//
// --- RECORRER AL REVES (de la ultima a la primera) ---
//   for (int i = arr.length - 1; i >= 0; i--) {
//       System.out.println(arr[i]);
//   }
//
// --- RELLENAR PIDIENDO LOS DATOS POR TECLADO ---
//   int[] arr = new int[5];
//   for (int i = 0; i < arr.length; i++) {
//       System.out.println("Dato " + (i + 1) + ":");
//       arr[i] = sc.nextInt();
//       sc.nextLine();
//   }
//
// --- MOSTRAR EN UNA LINEA ---
//   for (int i = 0; i < arr.length; i++) {
//       System.out.print(arr[i] + " ");
//   }
//   System.out.println();                  // salto de linea al acabar
//
// --- MOSTRAR CON FORMATO [1, 2, 4, 8] (sin coma al final) ---
//   System.out.print("[");
//   for (int i = 0; i < arr.length; i++) {
//       System.out.print(arr[i]);
//       if (i < arr.length - 1) {
//           System.out.print(", ");
//       }
//   }
//   System.out.println("]");
//
// --- SUMAR (acumulador) ---
//   int suma = 0;
//   for (int i = 0; i < arr.length; i++) {
//       suma += arr[i];
//   }
//
// --- MEDIA ---
//   double media = suma / (double) arr.length;
//   !!! Si suma es int y haces suma / arr.length -> DIVISION ENTERA (5 / 2 = 2).
//   !!! Si el array ya es double, sumar en un double: double suma = 0;  y  suma / arr.length
//
// --- MAXIMO Y MINIMO (empezar con la posicion 0, NO con 0) ---
//   int max = arr[0];
//   int min = arr[0];
//   for (int i = 1; i < arr.length; i++) {
//       if (arr[i] > max) { max = arr[i]; }
//       if (arr[i] < min) { min = arr[i]; }
//   }
//   (si empiezas con int min = 0 y todos son positivos, el minimo siempre sale 0: ERROR)
//   Para saber la POSICION del maximo: guardar tambien  posMax = i;  cuando cambias max.
//
// --- CONTAR CUANTAS VECES APARECE UN VALOR (contador) ---
//   int cont = 0;
//   for (int i = 0; i < arr.length; i++) {
//       if (arr[i] == num) {
//           cont++;
//       }
//   }
//
// --- BUSCAR SI EXISTE (bandera boolean) ---
//   boolean trobat = false;
//   for (int i = 0; i < arr.length; i++) {
//       if (arr[i] == num) {
//           trobat = true;
//       }
//   }
//   if (trobat) { ... } else { ... }
//   (NO pongas el else DENTRO del for: escribiria "no esta" en cada vuelta que no coincide)
//
// --- BUSCAR Y GUARDAR LA POSICION ---
//   int posicio = -1;                      // -1 = no encontrado
//   for (int i = 0; i < arr.length; i++) {
//       if (arr[i] == num) {
//           posicio = i;
//       }
//   }
//   if (posicio == -1) { "no esta" } else { "esta en la posicion " + posicio }
//
// --- RELLENAR CADA POSICION A PARTIR DE LA ANTERIOR (ej. dobles) ---
//   arr[0] = 1;
//   for (int i = 1; i < arr.length; i++) {   // empieza en 1, porque la 0 ya esta
//       arr[i] = arr[i - 1] * 2;
//   }
//
// --- PEDIR UNA POSICION AL USUARIO (validarla para que no explote) ---
//   int pos = sc.nextInt();
//   sc.nextLine();
//   if (pos >= 0 && pos < arr.length) {
//       System.out.println(arr[pos]);
//   } else {
//       System.out.println("Posicio incorrecta");
//   }
//   (alternativa: try { ... } catch (ArrayIndexOutOfBoundsException e) { ... })
//
// --- INTERCAMBIAR DOS POSICIONES (hace falta una variable auxiliar) ---
//   int aux = arr[i];
//   arr[i] = arr[j];
//   arr[j] = aux;


// =====================================================================
// 2B. PATRONES EXTRA 1D (de los ejercicios de preparacion)
// =====================================================================
// --- DOS ARRAYS EN PARALELO (la posicion i de uno va con la posicion i del otro) ---
//   Ej.: media ponderada (nota * peso). Los dos arrays tienen la misma longitud,
//   asi que vale usar la longitud de cualquiera de los dos.
//   int[] notes = {5, 6, 8, 7};
//   double[] pesos = {0.3, 0.2, 0.2, 0.3};
//   double mitjana = 0;
//   for (int i = 0; i < notes.length; i++) {
//       mitjana += notes[i] * pesos[i];
//   }
//
// --- DOS ACUMULADORES Y DOS CONTADORES EN UN SOLO RECORRIDO (aprobados / suspensos) ---
//   double sumaA = 0, sumaS = 0;
//   int contA = 0, contS = 0;
//   for (int i = 0; i < notes.length; i++) {
//       if (notes[i] >= 5) {                    // OJO: >= 5, el 5 es aprobado
//           sumaA += notes[i];
//           contA++;
//       } else {
//           sumaS += notes[i];
//           contS++;
//       }
//   }
//   // ANTES DE DIVIDIR comprueba que el contador no es 0 (si nadie aprueba):
//   if (contA > 0) { System.out.println("Mitjana aprovats: " + sumaA / contA); }
//   else           { System.out.println("No hi ha aprovats"); }
//   // int / 0 -> ArithmeticException | double 0.0 / 0 -> NaN (sale "NaN" por pantalla)
//
// --- FILTRAR UN ARRAY DE String POR LA PRIMERA LETRA ---
//   for (int i = 0; i < cotxes.length; i++) {
//       if (cotxes[i].charAt(0) == 'T') {       // charAt(0) = primer caracter (char, comillas simples)
//           System.out.println(cotxes[i]);
//       }
//   }
//   (distingue mayusculas: 'T' no es 't'. Para ignorar: Character.toLowerCase(cotxes[i].charAt(0)) == 't')
//
// --- DESPLAZAR A LA DERECHA {1,2,3,4,5} -> {5,1,2,3,4} ---
//   int ultim = arr[arr.length - 1];              // 1) guardar el que "sale" por la derecha
//   for (int i = arr.length - 1; i > 0; i--) {    // 2) recorrer DE ATRAS HACIA DELANTE
//       arr[i] = arr[i - 1];                      //    cada posicion copia a su vecina de la izquierda
//   }
//   arr[0] = ultim;                               // 3) el que salio entra por la izquierda
//   !!! Si recorres hacia delante, todas las posiciones acaban con el valor de arr[0] !!!
//
// --- DESPLAZAR A LA IZQUIERDA {1,2,3,4,5} -> {2,3,4,5,1} ---
//   int primer = arr[0];
//   for (int i = 0; i < arr.length - 1; i++) {    // recorrer HACIA DELANTE, hasta length - 2
//       arr[i] = arr[i + 1];
//   }
//   arr[arr.length - 1] = primer;
//
// --- NUMERO ENTERO -> ARRAY DE CIFRAS ---
//   int[] dig = new int[6];
//   int aux = num;                                // copia, para no perder num
//   for (int i = dig.length - 1; i >= 0; i--) {   // se rellena de DETRAS hacia delante
//       dig[i] = aux % 10;                        // % 10 = ultima cifra
//       aux = aux / 10;                           // / 10 = quita la ultima cifra
//   }
//   (a mano tambien vale: dig[0] = num / 100000;  dig[1] = (num % 100000) / 10000; ... dig[5] = num % 10;)
//   Para exigir 6 cifras: if (num < 100000 || num > 999999) { "numero incorrecte" }
//
// --- CAPICUA (palindromo): comparar los extremos hacia el centro ---
//   boolean capicua = true;                       // nombrar la bandera segun lo que significa true
//   for (int i = 0; i < dig.length / 2; i++) {    // basta con la MITAD del array
//       if (dig[i] != dig[dig.length - 1 - i]) {  // la opuesta de i es  length - 1 - i
//           capicua = false;
//       }
//   }
//   (misma idea para una palabra: char[] c = paraula.toCharArray(); y comparar c[i] con c[c.length - 1 - i])
//
// --- RELLENAR CON ALEATORIOS (ver 6B para Random) ---
//   for (int i = 0; i < notes.length; i++) {
//       notes[i] = r.nextDouble(0, 10);           // decimal entre 0 y 10
//   }
//
// --- ORDENAR Y USAR LOS EXTREMOS (alternativa a buscar max/min con un if) ---
//   Arrays.sort(temp);
//   int min = temp[0];                            // el menor queda en la primera posicion
//   int max = temp[temp.length - 1];              // el mayor queda en la ultima
//   (la suma y la media no cambian; lo que se pierde es el orden original)


// =====================================================================
// 3. ORDENAR
// =====================================================================
// Ordenar un array es lento si se hace a mano, por eso hay algoritmos
// (el de la burbuja / BubbleSort) o la funcion que ya viene hecha:
//
//   import java.util.Arrays;               // OBLIGATORIO arriba del todo
//   Arrays.sort(nombreDelArray);           // ordena de MENOR a MAYOR (modifica el array)
//
// Ejemplo:
//   int[] numeros = {1, 4, 7, 5, 7};
//   Arrays.sort(numeros);
//   for (int i = 0; i < numeros.length; i++) {
//       System.out.print(numeros[i] + " ");
//   }
//   // Salida: 1 4 5 7 7
//
// Funciona con int[], double[] y char[] (y String[], por orden alfabetico).
// !!! Arrays.sort ORDENA el propio array: el orden original se PIERDE.
//     Si necesitas el orden original, usalo ANTES de ordenar o no ordenes.
//
// --- DE MAYOR A MENOR: ordenar y recorrer AL REVES (no hay sort descendente) ---
//   Arrays.sort(arr);
//   for (int i = arr.length - 1; i >= 0; i--) {
//       System.out.println(arr[i]);
//   }
//
// --- RANKING (1., 2., 3. ...) de mayor a menor ---
//   Arrays.sort(punts);
//   int posicio = 1;
//   for (int i = punts.length - 1; i >= 0; i--) {
//       System.out.println(posicio + ". " + punts[i]);
//       posicio++;
//   }
//
// --- BUBBLESORT (burbuja) A MANO, de menor a mayor (por si lo piden) ---
//   for (int i = 0; i < arr.length - 1; i++) {
//       for (int j = 0; j < arr.length - 1 - i; j++) {
//           if (arr[j] > arr[j + 1]) {          // si estan desordenados, se intercambian
//               int aux = arr[j];
//               arr[j] = arr[j + 1];
//               arr[j + 1] = aux;
//           }
//       }
//   }
//   Idea: compara cada posicion con la siguiente y el mayor "sube" como una burbuja.


// =====================================================================
// 4. ARRAY BIDIMENSIONAL: CREAR Y ACCEDER
// =====================================================================
// QUE ES: un array que contiene OTROS arrays = una TABLA con FILAS y COLUMNAS.
//
//   int[][] arr = {{3,7},{2,2},{6,7},{4,5}};     // 4 filas, 2 columnas
//
//                 columna 0   columna 1
//      fila 0   ->    3           7
//      fila 1   ->    2           2
//      fila 2   ->    6           7
//      fila 3   ->    4           5
//
//   arr[0][1] = 7      arr[2][0] = 6      arr[3][1] = 5
//
// --- CASO 1: SE LOS DATOS (llaves dentro de llaves, una por fila) ---
//   int[][] arr = {{1,1},{4,4},{3,3}};           // 3 filas, 2 columnas
//   char[][] lletres = {{'a','c','e'},{'a','z','a'}};
//
// --- CASO 2: SOLO SE EL TAMANO ---
//   int[][] arr = new int[3][2];                 // new tipo[FILAS][COLUMNAS]
//   String[][] fruites = new String[2][3];       // 2 filas, 3 columnas
//
// --- INDICES: PRIMERO LA FILA (array "grande"), DESPUES LA COLUMNA (array "interior") ---
//   int[][] arr = {{1,1},{4,4},{3,3}};
//   arr[1]       -> la fila entera {4,4}
//   arr[1][1]    -> el segundo 4  (fila 1, columna 1)
//   arr[2][0]    -> el primer 3
//
// --- TAMANOS ---
//   arr.length        -> numero de FILAS
//   arr[i].length     -> numero de COLUMNAS de la fila i   (arr[0].length si todas son iguales)
//   Ultimo elemento:  arr[arr.length - 1][arr[0].length - 1]
//   (Si te piden "posiciones a mano" como en Multi1: pon los numeros, p. ej. bidi[2][3])
//
// --- VALORES POR DEFECTO con new: int 0 | double 0.0 | boolean false | String null ---
//   !!! Un String[][] sin rellenar tiene null: no hagas .equals sobre una posicion vacia !!!


// =====================================================================
// 5. RECORRER Y PATRONES TIPICOS (2D)
// =====================================================================
// RECORRER = UN for POR CADA DIMENSION (uno dentro de otro):
//   for (int i = 0; i < arr.length; i++) {            // i = FILA
//       for (int j = 0; j < arr[i].length; j++) {     // j = COLUMNA
//           System.out.print(arr[i][j] + " ");
//       }
//       System.out.println();                         // salto de linea al acabar CADA FILA
//   }
//   (el println() va DENTRO del for de las filas pero FUERA del de las columnas)
//
// --- MOSTRAR EN FORMATO TABLA (con tabulador entre columnas) ---
//   System.out.print(arr[i][j] + "\t");
//
// --- RECORRER UNA SOLA FILA (ej. la segunda = fila 1) ---
//   for (int j = 0; j < arr[1].length; j++) {
//       System.out.print(arr[1][j] + " ");
//   }
//
// --- RECORRER UNA SOLA COLUMNA (ej. la primera = columna 0) ---
//   for (int i = 0; i < arr.length; i++) {
//       System.out.print(arr[i][0] + " ");
//   }
//
// --- SUMAR TODO Y CONTAR ELEMENTOS ---
//   int suma = 0;
//   int cont = 0;
//   for (int i = 0; i < arr.length; i++) {
//       for (int j = 0; j < arr[i].length; j++) {
//           suma += arr[i][j];
//           cont++;
//       }
//   }
//   double media = suma / (double) cont;      // (double) para no hacer division entera
//
// --- SUMA DE CADA FILA ---
//   for (int i = 0; i < arr.length; i++) {
//       int sumaFila = 0;                      // se pone a 0 en CADA fila (dentro del primer for)
//       for (int j = 0; j < arr[i].length; j++) {
//           sumaFila += arr[i][j];
//       }
//       System.out.println("Fila " + i + ": " + sumaFila);
//   }
//
// --- MAXIMO / MINIMO CON SU POSICION ---
//   int max = arr[0][0];
//   int fMax = 0;
//   int cMax = 0;
//   for (int i = 0; i < arr.length; i++) {
//       for (int j = 0; j < arr[i].length; j++) {
//           if (arr[i][j] > max) {
//               max = arr[i][j];
//               fMax = i;
//               cMax = j;
//           }
//       }
//   }
//
// --- BUSCAR UN VALOR Y MOSTRAR TODAS SUS POSICIONES (+ mensaje si no esta) ---
//   int cont = 0;
//   for (int i = 0; i < arr.length; i++) {
//       for (int j = 0; j < arr[i].length; j++) {
//           if (arr[i][j] == valor) {
//               System.out.println("Fila " + i + ", columna " + j);
//               cont++;
//           }
//       }
//   }
//   if (cont == 0) {
//       System.out.println("No apareix");
//   }
//
// --- MODIFICAR UNA POSICION QUE ELIGE EL USUARIO ---
//   El usuario cuenta desde 1 (fila 1 = primera) pero el array desde 0 -> RESTAR 1:
//   arr[fila - 1][columna - 1] = nuevoValor;
//   Valida antes que fila y columna existen:
//   if (fila >= 1 && fila <= arr.length && columna >= 1 && columna <= arr[0].length) { ... }
//
// --- RELLENAR PIDIENDO POR TECLADO ---
//   for (int i = 0; i < arr.length; i++) {
//       for (int j = 0; j < arr[i].length; j++) {
//           System.out.println("Fila " + (i + 1) + ", columna " + (j + 1) + ":");
//           arr[i][j] = sc.nextInt();
//           sc.nextLine();
//       }
//   }
//
// --- MOSTRAR RAPIDO (SOLO PARA PROBAR, NUNCA EN ENTREGA NI EXAMEN) ---
//   System.out.println(Arrays.deepToString(arr));   // [[1, 1], [4, 4], [3, 3]]
//   !!! La profe lo dice claro: deepToString solo para pruebas. En el examen: DOS for. !!!


// =====================================================================
// 5B. PATRONES EXTRA 2D (de los ejercicios de preparacion y del mapa)
// =====================================================================
// --- MATRIZ DE TAMANO ELEGIDO POR EL USUARIO ---
//   int files = sc.nextInt();   sc.nextLine();
//   int columnes = sc.nextInt();   sc.nextLine();
//   int[][] matriu = new int[files][columnes];     // el tamano pueden ser variables, no solo numeros
//
// --- RELLENAR CON 0 y 1 ALEATORIOS Y MOSTRAR ---
//   for (int i = 0; i < matriu.length; i++) {
//       for (int j = 0; j < matriu[i].length; j++) {
//           matriu[i][j] = r.nextInt(0, 2);        // 0 o 1 (el limite superior NO entra)
//           System.out.print(matriu[i][j]);
//       }
//       System.out.println();
//   }
//
// --- ES CUADRADA? ---
//   if (matriu.length == matriu[0].length) { ... }   // filas == columnas
//
// --- MATRIZ IDENTIDAD (cuadrada + diagonal principal a 1 + resto a 0) ---
//   if (files != columnes) {
//       System.out.println("No es identitat: no es quadrada");
//   } else {
//       boolean identitat = true;
//       for (int i = 0; i < matriu.length; i++) {
//           for (int j = 0; j < matriu[i].length; j++) {
//               if (i == j) {                       // DIAGONAL PRINCIPAL: fila == columna
//                   if (matriu[i][j] != 1) { identitat = false; }
//               } else {
//                   if (matriu[i][j] != 0) { identitat = false; }
//               }
//           }
//       }
//       if (identitat) { "Identitat" } else { "No identitat" }
//   }
//   Para probarla con una identidad segura:  int[][] matriu = {{1,0,0},{0,1,0},{0,0,1}};
//
// --- DIAGONALES (por si cae una variante) ---
//   Diagonal principal (\):  i == j                  -> matriu[i][i]
//   Diagonal secundaria (/): i + j == matriu.length - 1   -> matriu[i][matriu.length - 1 - i]
//   int sumaDiag = 0;
//   for (int i = 0; i < matriu.length; i++) {
//       sumaDiag += matriu[i][i];                    // un solo for, porque solo hay una j por cada i
//   }
//
// --- SUMA DE CADA COLUMNA (el for de columnas va por FUERA) ---
//   for (int j = 0; j < arr[0].length; j++) {
//       int sumaCol = 0;
//       for (int i = 0; i < arr.length; i++) {
//           sumaCol += arr[i][j];
//       }
//       System.out.println("Columna " + j + ": " + sumaCol);
//   }
//
// --- TRASPUESTA (filas <-> columnas): el nuevo array tiene el tamano al reves ---
//   int[][] t = new int[arr[0].length][arr.length];
//   for (int i = 0; i < arr.length; i++) {
//       for (int j = 0; j < arr[i].length; j++) {
//           t[j][i] = arr[i][j];
//       }
//   }
//
// --- CONTAR POR TIPO DE CARACTER (varios contadores en el mismo recorrido) ---
//   if (Character.isUpperCase(c[i][j])) { majuscules++; }
//   if (Character.isLowerCase(c[i][j])) { minuscules++; }
//   if (Character.isDigit(c[i][j]))     { digits++; }
//   (el mismo "if" funciona tambien con Character.isLetter, ver 6B)
//
// --- CONTAR PAREDES, CAMINOS Y TOTAL DEL MAPA (Prep 9) ---
//   int parets = 0, camins = 0;
//   for (int i = 0; i < mapa.length; i++) {
//       for (int j = 0; j < mapa[i].length; j++) {
//           if (mapa[i][j] == 'X') { parets++; }
//           if (mapa[i][j] == '-') { camins++; }
//       }
//   }
//   int total = mapa.length * mapa[0].length;        // filas x columnas (= parets + camins)
//
// --- ARRAY 2D USADO COMO "DICCIONARIO": fila 0 = claves, fila 1 = valores (Prep 12) ---
//   char[][] test = {{'1','2','3'},{'a','c','b'}};
//   if (test[0][i] == pregunta) {
//       System.out.println("Resposta: " + test[1][i]);     // la respuesta esta en la MISMA columna, fila 1
//   }
//   (aqui solo se recorre UNA dimension: for (int i = 0; i < test[0].length; i++))
//
// --- MOSTRAR MAXIMO CON FILA Y COLUMNA: cuidado con 0 o 1 ---
//   Los indices del array empiezan en 0. Si el enunciado habla de "fila 1, columna 1" para
//   el usuario, suma 1 al imprimir: (filaMax + 1) y (colMax + 1). Si no dice nada, copia el
//   formato del ejemplo del enunciado.


// =====================================================================
// 6. ARRAYS DE char Y String
// =====================================================================
// char[][] lletres = {{'a','c'},{'z','a'}};      // char -> comillas SIMPLES 'a'
// String[] noms = {"Ana", "Pau"};                // String -> comillas DOBLES "Ana"
//
// COMPARAR:
//   char:    if (lletres[i][j] == 'a')                  // con == (comillas simples)
//   String:  if (fruites[i][j].equals("Kiwi"))          // NUNCA con ==
//            if (fruites[i][j].equalsIgnoreCase("kiwi"))   // ignora mayusculas
//
// LEER UN char DEL TECLADO (no existe nextChar):
//   char l = sc.nextLine().charAt(0);
//   (si el usuario no escribe nada, charAt(0) falla: StringIndexOutOfBoundsException)
//   Para ignorar mayusculas:  char l = Character.toLowerCase(sc.nextLine().charAt(0));
//
// String -> array de char (letra a letra):
//   char[] arr = paraula.toCharArray();      // "roma" -> {'r','o','m','a'}
//   Despues se puede ordenar con Arrays.sort(arr);
//
// ANAGRAMAS (idea): pasar las dos palabras a minusculas (.toLowerCase()), convertirlas
//   en char[] con toCharArray(), ordenar las dos con Arrays.sort y comprobar que son iguales.
//   Dos palabras con distinto numero de letras NO pueden ser anagramas.
//
// COMPARAR DOS ARRAYS: NO se puede con ==  ni con .equals (compara referencias).
//   Opcion A (si te la dejan usar):  Arrays.equals(a1, a2)    // true si son identicos
//   Opcion B (a mano):  mirar primero length y despues posicion a posicion (ver UniExtra).
//
// !!! IMPRIMIR un array directamente (System.out.println(arr)) NO muestra los datos,
//     sale algo como [I@1b6d3586. Hay que recorrerlo con un for.


// =====================================================================
// 6B. UTILIDADES: Random, Character, LEER char, CAST, TERNARIA
// =====================================================================
// --- Random (numeros aleatorios) ---
//   import java.util.Random;
//   Random r = new Random();
//   r.nextInt(5)           -> entero de 0 a 4   (el numero que pones NO sale)
//   r.nextInt(0, 2)        -> 0 o 1             (entre a y b-1)
//   r.nextInt(1, 7)        -> de 1 a 6          (un dado)
//   r.nextDouble(0, 10)    -> decimal entre 0 y 10
//   r.nextDouble() * 10    -> lo mismo, version antigua (Java anterior a 17)
//
// --- Character (reciben un char y devuelven boolean) ---
//   Character.isLetter(c)      Character.isDigit(c)
//   Character.isUpperCase(c)   Character.isLowerCase(c)
//   Character.toLowerCase(c)   Character.toUpperCase(c)   (devuelven el char convertido)
//
// --- LEER UN char DEL USUARIO (dos formas que usa la profe) ---
//   char c = sc.next().charAt(0);          // next() lee UNA palabra (hasta el espacio)
//   char c = sc.nextLine().charAt(0);      // nextLine() lee la linea entera
//   !!! Si despues de un sc.next() haces sc.nextLine(), leera "" (queda el ENTER): limpiar con sc.nextLine() !!!
//   !!! Si el usuario no escribe nada con nextLine(), charAt(0) falla (StringIndexOutOfBounds) !!!
//
// --- CAST A double (evitar la division entera) ---
//   double mitjana = (double) suma / temp.length;      // suma es int
//   double mitjana = suma / (double) temp.length;      // tambien vale
//   (si hicieras (double) (suma / temp.length) ya habria dividido en entero: MAL)
//
// --- DECLARAR VARIAS VARIABLES A LA VEZ (lo usa la profe) ---
//   int suma = 0, cont = 0, min = temp[0], max = temp[0];
//   double sumaA = 0, sumaS = 0;
//
// --- TERNARIA PARA SINGULAR / PLURAL (Prep 10) ---
//   System.out.println("Apareix " + (cont > 1 ? cont + " vegades" : "1 vegada"));
//
// --- ACENTOS RAROS EN LA CONSOLA DE NETBEANS (la profe lo pone en sus programas) ---
//   import java.io.PrintStream;
//   // dentro de la clase, ANTES del main:
//   static {
//       System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
//       System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
//   }


// =====================================================================
// 7. ERRORES TIPICOS (REVISAR ANTES DE ENTREGAR)
// =====================================================================
// [ ] i <= arr.length  en vez de  i < arr.length   -> ArrayIndexOutOfBoundsException
// [ ] Pensar que el primer elemento es el 1 (es el 0) y el ultimo es length - 1
// [ ] arr.length() o texto.length : arr.length SIN parentesis, String .length() CON
// [ ] Intercambiar filas y columnas en [][]: siempre arr[FILA][COLUMNA]
// [ ] Usar arr.length para las columnas: las columnas son arr[i].length
// [ ] println() de salto de linea mal colocado en el 2D (dentro del for de columnas)
// [ ] Empezar max/min con 0 en vez de con arr[0]
// [ ] Division entera en la media (usar (double) o sumar en un double)
// [ ] Poner el else del "encontrado" DENTRO del for (usar boolean/contador)
// [ ] Strings comparados con == (usar .equals); char con comillas dobles
// [ ] Olvidar sc.nextLine() despues de nextInt()/nextDouble()
// [ ] Olvidar el import java.util.Arrays; al usar Arrays.sort
// [ ] Ordenar con Arrays.sort y despues querer el orden original (se pierde)
// [ ] Usar Arrays.deepToString en la entrega/examen (PROHIBIDO por la profe)
// [ ] Declarar el array con new y olvidar rellenarlo (queda 0 / null)
// [ ] Copiar un array con  b = a;  -> NO copia, las dos variables apuntan al MISMO array
// [ ] Un array NO se puede agrandar: si necesitas mas posiciones, creas uno nuevo mas grande
// [ ] Pedir una posicion al usuario sin restar 1 (el usuario cuenta desde 1, el array desde 0)
// [ ] Falta el import (Alt+Shift+I)
// [ ] Mensajes: copiar EXACTAMENTE el texto que pide el enunciado
// [ ] Desplazar un array recorriendolo hacia delante (todo queda igual al primero): ir de atras a delante
// [ ] Olvidar guardar el elemento que "sale" (ultim / primer) ANTES de desplazar
// [ ] Dividir la media entre un contador que vale 0 (nadie aprobo): int -> excepcion, double -> NaN
// [ ] Aprobados con > 5 (el 5 se queda fuera): usar >= 5
// [ ] r.nextInt(0, 2) da 0 o 1; r.nextInt(5) da de 0 a 4 (el limite superior NUNCA sale)
// [ ] Capicua: la posicion opuesta de i es length - 1 - i (no length - i)
// [ ] Bandera con nombre confuso (iguals = true cuando NO son iguales): nombrala segun lo que significa true
// [ ] Matriz identidad: comprobar que es cuadrada ANTES de mirar la diagonal
// [ ] Suma por filas: poner el acumulador a 0 DENTRO del primer for (en cada fila)
// [ ] Ordenar con sort y despues imprimir "el orden original"
// [ ] sc.next() deja el ENTER en el buffer; si despues lees con nextLine(), sale vacio
// [ ] Enunciado y solucion de la profe no coinciden (ej. pesos 0.3,0.2,0.2,0.3 vs 0.3,0.2,0.3,0.2):
//     sigue SIEMPRE lo que dice el enunciado del examen
// ESTRATEGIA EXAMEN: 1) lee todos los enunciados y empieza por el mas facil.
// 2) Dibuja el array en papel (cajones con su indice) antes de escribir el for.
// 3) Primero que funcione con datos buenos, despues controla errores.
// 4) Prueba SIEMPRE con la primera posicion, la ultima y un valor que no este.


// =====================================================================
// 8. SOLUCIONES MODELO (Uni1-Uni8, UniExtra, Multi1-Multi7 + Extra)
// =====================================================================
// (los textos de salida estan en catalan porque los enunciados lo estan)

// ---------- UNI1: array de 5 temperaturas, mostrar posiciones 1 y 4, pedir una posicion ----------
//   double[] temperatures = {10.5, 12.3, 18.4, 22.3, 17.5};
//   System.out.println("Posicio 1: " + temperatures[1]);       // 12.3
//   System.out.println("Posicio 4: " + temperatures[4]);       // 17.5
//   System.out.println("Quina posicio vols veure?");
//   int pos = sc.nextInt();
//   sc.nextLine();
//   if (pos >= 0 && pos < temperatures.length) {
//       System.out.println("Valor: " + temperatures[pos]);
//   } else {
//       System.out.println("Posicio incorrecta");
//   }

// ---------- UNI2: mostrar el array, pedir un numero y contar cuantas veces sale ----------
//   int[] valors = {45, 23, 67, 12, 89, 72, 39, 19, 89, 23, 13, 89};
//   for (int i = 0; i < valors.length; i++) {
//       System.out.print(valors[i] + " ");
//   }
//   System.out.println();
//   System.out.println("Introdueix un numero:");
//   int num = sc.nextInt();
//   sc.nextLine();
//   int cont = 0;
//   for (int i = 0; i < valors.length; i++) {
//       if (valors[i] == num) {
//           cont++;
//       }
//   }
//   System.out.println("El numero " + num + " apareix " + cont + " vegades");

// ---------- UNI3: media aritmetica de las notas de 12 alumnos ----------
//   double[] arrayNotes = {3, 5.5, 2, 10, 4.9, 8, 8.5, 7, 6.6, 0.25, 9, 7};
//   double suma = 0;
//   for (int i = 0; i < arrayNotes.length; i++) {
//       suma += arrayNotes[i];
//   }
//   double mitjana = suma / arrayNotes.length;
//   System.out.println("Mitjana: " + mitjana);          // 71.75 / 12 = 5.979...

// ---------- UNI4: (sobre Uni3) nota maxima y minima ----------
//   double max = arrayNotes[0];
//   double min = arrayNotes[0];
//   for (int i = 1; i < arrayNotes.length; i++) {
//       if (arrayNotes[i] > max) {
//           max = arrayNotes[i];
//       }
//       if (arrayNotes[i] < min) {
//           min = arrayNotes[i];
//       }
//   }
//   System.out.println("Nota maxima: " + max);          // 10.0
//   System.out.println("Nota minima: " + min);          // 0.25

// ---------- UNI5: array de 20 posiciones, cada una el doble de la anterior ----------
//   int[] arr = new int[20];
//   arr[0] = 1;
//   for (int i = 1; i < arr.length; i++) {
//       arr[i] = arr[i - 1] * 2;
//   }
//   System.out.print("[");
//   for (int i = 0; i < arr.length; i++) {
//       System.out.print(arr[i]);
//       if (i < arr.length - 1) {
//           System.out.print(", ");
//       }
//   }
//   System.out.println("]");
//   // [1, 2, 4, 8, ... , 524288]

// ---------- UNI6: (sobre Uni3) preguntar notas hasta que el usuario ponga -1 ----------
//   double nota;
//   do {
//       System.out.println("Nota a cercar (-1 per sortir):");
//       nota = sc.nextDouble();
//       sc.nextLine();
//       if (nota != -1) {
//           boolean trobada = false;
//           for (int i = 0; i < arrayNotes.length; i++) {
//               if (arrayNotes[i] == nota) {
//                   trobada = true;
//               }
//           }
//           if (trobada) {
//               System.out.println("Hi es");
//           } else {
//               System.out.println("No hi es");
//           }
//       }
//   } while (nota != -1);
//   // Ojo: con el array de Uni3 el 5 NO esta (hay un 5.5); el ejemplo de la diapositiva es ilustrativo.
//   // Ojo: el decimal se escribe con COMA (8,1) segun la region del ordenador.

// ---------- UNI7: marcas 100m, ordenar y mostrar de menor a mayor y de mayor a menor ----------
//   import java.util.Arrays;
//   double[] marques = {10.01, 9.95, 9.93, 9.80, 9.89, 9.84, 9.98};   // orden de carril (se respeta al crearlo)
//   Arrays.sort(marques);
//   System.out.println("De mes baixa a mes alta:");
//   for (int i = 0; i < marques.length; i++) {
//       System.out.println(marques[i]);
//   }
//   System.out.println("De mes alta a mes baixa:");
//   for (int i = marques.length - 1; i >= 0; i--) {
//       System.out.println(marques[i]);
//   }

// ---------- UNI8: ranking de 6 jugadores de mayor a menor ----------
//   int[] punts = {120, 450, 80, 920, 310, 600};
//   Arrays.sort(punts);
//   int posicio = 1;
//   for (int i = punts.length - 1; i >= 0; i--) {
//       System.out.println(posicio + ". " + punts[i]);
//       posicio++;
//   }
//   // 1. 920   2. 600   3. 450   4. 310   5. 120   6. 80

// ---------- UNIEXTRA: dos palabras, son anagramas? ----------
//   System.out.println("Primera paraula:");
//   String p1 = sc.nextLine().toLowerCase();
//   System.out.println("Segona paraula:");
//   String p2 = sc.nextLine().toLowerCase();
//   char[] a1 = p1.toCharArray();
//   char[] a2 = p2.toCharArray();
//   Arrays.sort(a1);
//   Arrays.sort(a2);
//   boolean iguals = a1.length == a2.length;     // si la longitud es distinta, ya no lo son
//   if (iguals) {
//       for (int i = 0; i < a1.length; i++) {
//           if (a1[i] != a2[i]) {
//               iguals = false;
//           }
//       }
//   }
//   if (iguals) {
//       System.out.println("Son anagrames");
//   } else {
//       System.out.println("No son anagrames");
//   }
//   // (con Arrays.equals(a1, a2) se haria en una sola linea, si te dejan usarlo)

// ---------- MULTI1: elemento de la ultima posicion (posiciones a mano) ----------
//   int[][] bidi = {{9,4,9,5},{7,2,4,2},{3,8,0,6}};
//   System.out.println("Ultim element: " + bidi[2][3]);      // 6

// ---------- MULTI2: todos los elementos de la segunda fila ----------
//   for (int j = 0; j < bidi[1].length; j++) {
//       System.out.print(bidi[1][j] + " ");                  // 7 2 4 2
//   }
//   System.out.println();

// ---------- MULTI3 y MULTI4: suma de todos los elementos y media ----------
//   int suma = 0;
//   int cont = 0;
//   for (int i = 0; i < bidi.length; i++) {
//       for (int j = 0; j < bidi[i].length; j++) {
//           suma += bidi[i][j];
//           cont++;
//       }
//   }
//   System.out.println("Suma: " + suma);                     // 59
//   System.out.println("Mitjana: " + suma / (double) cont);  // 59 / 12 = 4.916...

// ---------- MULTI5: cambiar la letra de una posicion (fila y columna del usuario) ----------
//   char[][] lletres = {{'a','c','e'},{'a','z','a'},{'l','c','z'},{'p','s','a'}};
//   System.out.println("Fila (1-" + lletres.length + "):");
//   int f = sc.nextInt();
//   sc.nextLine();
//   System.out.println("Columna (1-" + lletres[0].length + "):");
//   int c = sc.nextInt();
//   sc.nextLine();
//   if (f < 1 || f > lletres.length || c < 1 || c > lletres[0].length) {
//       System.out.println("Posicio incorrecta");
//   } else {
//       System.out.println("Abans:");
//       for (int i = 0; i < lletres.length; i++) {
//           for (int j = 0; j < lletres[i].length; j++) {
//               System.out.print(lletres[i][j] + " ");
//           }
//           System.out.println();
//       }
//       System.out.println("Nova lletra:");
//       char nova = sc.nextLine().charAt(0);
//       lletres[f - 1][c - 1] = nova;                         // restar 1: el usuario cuenta desde 1
//       System.out.println("Despres:");
//       for (int i = 0; i < lletres.length; i++) {
//           for (int j = 0; j < lletres[i].length; j++) {
//               System.out.print(lletres[i][j] + " ");
//           }
//           System.out.println();
//       }
//   }

// ---------- MULTI6: apariciones de una letra (mensaje si no sale) ----------
//   System.out.println("Quina lletra busques?");
//   char lletra = sc.nextLine().charAt(0);
//   int cont = 0;
//   for (int i = 0; i < lletres.length; i++) {
//       for (int j = 0; j < lletres[i].length; j++) {
//           if (lletres[i][j] == lletra) {
//               System.out.println("Trobada a fila " + (i + 1) + ", columna " + (j + 1));
//               cont++;
//           }
//       }
//   }
//   if (cont == 0) {
//       System.out.println("La lletra no apareix");
//   }

// ---------- MULTI7: tabla 2x3 de frutas rellenada por el usuario ----------
//   String[][] fruites = new String[2][3];
//   for (int i = 0; i < fruites.length; i++) {
//       for (int j = 0; j < fruites[i].length; j++) {
//           System.out.println("Fruita fila " + (i + 1) + ", columna " + (j + 1) + ":");
//           fruites[i][j] = sc.nextLine();
//       }
//   }
//   // mostrar en formato tabla (el \t separa las columnas)
//   for (int i = 0; i < fruites.length; i++) {
//       for (int j = 0; j < fruites[i].length; j++) {
//           System.out.print(fruites[i][j] + "\t");
//       }
//       System.out.println();
//   }
//
// ---------- MULTI7 EXTRA: la fruta existe? en que posicion? ----------
//   System.out.println("Quina fruita busques?");
//   String buscada = sc.nextLine();
//   boolean existeix = false;
//   for (int i = 0; i < fruites.length; i++) {
//       for (int j = 0; j < fruites[i].length; j++) {
//           if (fruites[i][j].equalsIgnoreCase(buscada)) {         // String -> equals, no ==
//               System.out.println("Existeix: fila " + (i + 1) + ", columna " + (j + 1));
//               existeix = true;
//           }
//       }
//   }
//   if (!existeix) {
//       System.out.println("La fruita no existeix");
//   }


// =====================================================================
// 8B. EJERCICIOS DE PREPARACION DEL EXAMEN (PDF extra, 1-13) - SOLUCIONES
// =====================================================================
// (basadas en las soluciones de la profe; donde hay una trampa o un fallo esta avisado)

// ---------- PREP 1: temperaturas, media, minima y maxima ----------
//   int[] temp = {20, 25, 21, 16, 17, 19, 21, 23, 24, 22, 25, 15, 21, 23};
//   int suma = 0;
//   int min = temp[0];
//   int max = temp[0];
//   for (int i = 0; i < temp.length; i++) {
//       suma += temp[i];
//       if (temp[i] < min) { min = temp[i]; }
//       if (temp[i] > max) { max = temp[i]; }
//   }
//   double mitjana = (double) suma / temp.length;
//   System.out.println("La mitjana de la temp es: " + mitjana);      // 292 / 14 = 20.857...
//   System.out.println("La temperatura minima es: " + min);          // 15
//   System.out.println("La temperatura maxima es: " + max);          // 25
//   // VERSION CON SORT (menos lineas, pero pierde el orden):
//   //   Arrays.sort(temp);  ->  min = temp[0];  max = temp[temp.length - 1];
//   //   (la suma se sigue haciendo con un for)

// ---------- PREP 2: 10 notas aleatorias, media de aprobados y suspensos + cuantos hay ----------
//   double[] notes = new double[10];
//   Random r = new Random();
//   double sumaA = 0, sumaS = 0;
//   int contA = 0, contS = 0;
//   System.out.print("Llistat de notes: ");
//   for (int i = 0; i < notes.length; i++) {
//       notes[i] = r.nextDouble(0, 10);
//       System.out.print(notes[i] + " ");
//       if (notes[i] >= 5) {
//           sumaA += notes[i];
//           contA++;
//       } else {
//           sumaS += notes[i];
//           contS++;
//       }
//   }
//   System.out.println();
//   System.out.println("Aprovats: " + contA + " | Suspesos: " + contS);   // el enunciado pide las cantidades
//   if (contA > 0) { System.out.println("Mitjana aprovats: " + sumaA / contA); }
//   if (contS > 0) { System.out.println("Mitjana suspesos: " + sumaS / contS); }
//   // La solucion de la profe usa < 5 y > 5 (el 5 exacto no cuenta nunca) y no imprime las
//   // cantidades: aqui esta corregido.

// ---------- PREP 3: nota final con pesos (dos arrays paralelos) ----------
//   int[] notes = {5, 6, 8, 7};
//   double[] pesos = {0.3, 0.2, 0.2, 0.3};          // EL ENUNCIADO dice 0.3, 0.2, 0.2 y 0.3
//   double notaFinal = 0;
//   for (int i = 0; i < notes.length; i++) {
//       notaFinal += notes[i] * pesos[i];
//   }
//   System.out.println("Nota final: " + notaFinal);  // 6.4 (puede salir con algun decimal raro)
//   // OJO: el archivo de solucion de la profe usa {0.3, 0.2, 0.3, 0.2} (daria 6.5), que no es el del enunciado.

// ---------- PREP 4: marcas de coche que empiezan por T ----------
//   String[] cotxes = {"Toyota", "Mercedes-Benz", "Ford", "BMW", "Honda", "Tesla", "Volkswagen"};
//   for (int i = 0; i < cotxes.length; i++) {
//       if (cotxes[i].charAt(0) == 'T') {
//           System.out.println(cotxes[i]);                   // Toyota, Tesla
//       }
//   }

// ---------- PREP 5: simbolo del usuario, esta en el array? ----------
//   char[] simbols = {'?', '?', '*', '-', '*', '?', '*', '+', '+'};
//   System.out.print("Introdueix un simbol: ");
//   char simbol = sc.next().charAt(0);
//   boolean trobat = false;
//   for (int i = 0; i < simbols.length; i++) {
//       if (simbol == simbols[i]) {
//           trobat = true;
//       }
//   }
//   if (trobat) { System.out.println("S'ha trobat el simbol"); }
//   else        { System.out.println("No s'ha trobat el simbol"); }

// ---------- PREP 6 (extra): desplazar a la derecha {1,2,3,4,5} -> {5,1,2,3,4} ----------
//   int[] arr = {1, 2, 3, 4, 5};
//   int ultim = arr[arr.length - 1];
//   for (int i = arr.length - 1; i > 0; i--) {
//       arr[i] = arr[i - 1];
//   }
//   arr[0] = ultim;
//   for (int i = 0; i < arr.length; i++) {
//       System.out.print(arr[i]);                            // 51234
//   }
//   System.out.println();

// ---------- PREP 7 (extra): numero de 6 cifras en array y comprobar capicua ----------
//   System.out.println("Introdueix un numero de 6 digits:");
//   int num = sc.nextInt();
//   sc.nextLine();
//   int[] dig = new int[6];
//   int aux = num;
//   for (int i = dig.length - 1; i >= 0; i--) {
//       dig[i] = aux % 10;
//       aux = aux / 10;
//   }
//   boolean capicua = true;
//   for (int i = 0; i < dig.length / 2; i++) {
//       if (dig[i] != dig[dig.length - 1 - i]) {
//           capicua = false;
//       }
//   }
//   if (capicua) { System.out.println("Es capicua"); }
//   else         { System.out.println("No es capicua"); }
//   // 123321 -> capicua | 123456 -> no. (la profe lo hace con / y % a mano y una bandera "iguals"
//   // que vale true cuando NO es capicua: confuso, mejor como arriba)

// ---------- PREP 8: array 3x3, valor mas alto y su fila y columna ----------
//   int[][] arr = {{1, 1, 1}, {2, 2, 5}, {3, 3, 3}};
//   int maxim = arr[0][0], filaMaxim = 0, columnaMaxim = 0;
//   for (int i = 0; i < arr.length; i++) {
//       for (int j = 0; j < arr[i].length; j++) {
//           if (arr[i][j] > maxim) {
//               maxim = arr[i][j];
//               filaMaxim = i;
//               columnaMaxim = j;
//           }
//       }
//   }
//   System.out.println("El valor maxim es " + maxim + " situat a Fila: " + filaMaxim + " Columna: " + columnaMaxim);
//   // -> 5, fila 1, columna 2 (empezando en 0)

// ---------- PREP 9: mapa de la practica, contar paredes, caminos y casillas totales ----------
//   char[][] mapa = {{'-','-','-','-','-'},{'-','-','-','X','X'},{'-','X','-','-','-'},{'X','-','-','-','-'},{'-','-','X','X','-'}};
//   int contCami = 0, contParets = 0;
//   for (int i = 0; i < mapa.length; i++) {
//       for (int j = 0; j < mapa[i].length; j++) {
//           if (mapa[i][j] == 'X') { contParets++; }
//           if (mapa[i][j] == '-') { contCami++; }
//       }
//   }
//   System.out.println("El numero de camins lliures es " + contCami);          // 19
//   System.out.println("El numero de parets es " + contParets);                // 6
//   System.out.println("El numero de caselles es " + mapa.length * mapa[0].length);   // 25

// ---------- PREP 10: caracter del usuario, esta? cuantas veces? ----------
//   char[][] caracters = {{'a','B','3','x'},{'d','E','7','a'},{'Z','1','u','m'}};
//   System.out.print("Introdueix un caracter: ");
//   char caracter = sc.next().charAt(0);
//   int cont = 0;
//   for (int i = 0; i < caracters.length; i++) {
//       for (int j = 0; j < caracters[i].length; j++) {
//           if (caracters[i][j] == caracter) {
//               cont++;
//           }
//       }
//   }
//   if (cont > 0) {
//       System.out.println("El caracter apareix " + (cont > 1 ? cont + " vegades." : "1 vegada."));
//   } else {
//       System.out.println("El caracter no apareix a l'array.");
//   }
//   // distingue mayusculas: 'a' aparece 2 veces, 'A' 0.

// ---------- PREP 11: mayusculas, minusculas y digitos del mismo array ----------
//   int majuscules = 0, minuscules = 0, digits = 0;
//   for (int i = 0; i < caracters.length; i++) {
//       for (int j = 0; j < caracters[i].length; j++) {
//           if (Character.isUpperCase(caracters[i][j])) { majuscules++; }
//           if (Character.isLowerCase(caracters[i][j])) { minuscules++; }
//           if (Character.isDigit(caracters[i][j]))     { digits++; }
//       }
//   }
//   System.out.println("Majuscules: " + majuscules);      // 3  (B, E, Z)
//   System.out.println("Minuscules: " + minuscules);      // 6  (a, x, d, a, u, m)
//   System.out.println("Digits: " + digits);              // 3  (3, 7, 1)

// ---------- PREP 12: examen tipo test, respuesta correcta de una pregunta ----------
//   char[][] test = {{'1','2','3','4','5','6','7','8','9'},{'a','c','b','d','a','b','c','a','d'}};
//   System.out.print("Quina pregunta vols consultar? ");
//   char pregunta = sc.next().charAt(0);
//   boolean trobada = false;
//   for (int i = 0; i < test[0].length; i++) {
//       if (test[0][i] == pregunta) {
//           System.out.println("La resposta correcta es " + test[1][i]);
//           trobada = true;
//       }
//   }
//   if (!trobada) { System.out.println("Aquesta pregunta no existeix"); }   // la solucion de la profe no lo pone

// ---------- PREP 13 (extra): matriz aleatoria de 0 y 1, es identidad? ----------
//   System.out.println("Introdueix les files:");
//   int files = sc.nextInt();
//   sc.nextLine();
//   System.out.println("Introdueix les columnes:");
//   int columnes = sc.nextInt();
//   sc.nextLine();
//   int[][] matriu = new int[files][columnes];
//   Random r = new Random();
//   for (int i = 0; i < matriu.length; i++) {
//       for (int j = 0; j < matriu[i].length; j++) {
//           matriu[i][j] = r.nextInt(0, 2);
//           System.out.print(matriu[i][j]);
//       }
//       System.out.println();
//   }
//   if (files != columnes) {
//       System.out.println("La matriu no es identitat: numero de files i columnes diferent");
//   } else {
//       boolean identitat = true;
//       for (int i = 0; i < matriu.length; i++) {
//           for (int j = 0; j < matriu[i].length; j++) {
//               if (i == j) {
//                   if (matriu[i][j] != 1) { identitat = false; }
//               } else {
//                   if (matriu[i][j] != 0) { identitat = false; }
//               }
//           }
//       }
//       if (identitat) { System.out.println("Identitat"); }
//       else           { System.out.println("No identitat"); }
//   }


// =====================================================================
// 9. TRUCOS PARA LA PRACTICA "ESCAPA SI POTS!" (MAPA 2D)
// =====================================================================
// MAPA FIJO (X = pared, - = casilla libre) en un char[][] de 5x5:
//   char[][] mapa = {
//       {'-', '-', '-', '-', '-'},
//       {'-', '-', '-', 'X', 'X'},
//       {'-', 'X', '-', '-', '-'},
//       {'X', '-', '-', '-', '-'},
//       {'-', '-', 'X', 'X', '-'}
//   };
//
// GUIAS NUMERICAS (1 a 5, NO forman parte del array): se imprimen aparte
//   System.out.println("  1 2 3 4 5");
//   for (int i = 0; i < mapa.length; i++) {
//       System.out.print((i + 1) + " ");                 // guia de la fila
//       for (int j = 0; j < mapa[i].length; j++) {
//           System.out.print(mapa[i][j] + " ");
//       }
//       System.out.println();
//   }
//
// POSICIONES: el usuario da 1-5, el array va de 0-4  ->  restar 1:
//   int fp = filaUsuario - 1;   int cp = columnaUsuario - 1;
//
// NO GUARDAR P Y D DENTRO DEL ARRAY (mas facil): guardar sus coordenadas en variables
//   (fp, cp) y (fd, cd) y, al DIBUJAR, escribir 'P' o 'D' si i == fp && j == cp, etc.
//   Asi la pared y la casilla libre del mapa no se estropean al mover.
//
// MOVIMIENTO (w arriba, s abajo, a izquierda, d derecha):
//   int nf = fp;   int nc = cp;                     // nueva posicion "candidata"
//   if (mov.equals("w")) { nf--; }
//   else if (mov.equals("s")) { nf++; }
//   else if (mov.equals("a")) { nc--; }
//   else if (mov.equals("d")) { nc++; }
//
// COMPROBAR ANTES DE MOVER (primero los limites, despues la pared, EN ESTE ORDEN):
//   if (nf < 0 || nf > 4 || nc < 0 || nc > 4 || mapa[nf][nc] == 'X') {
//       System.out.println("Moviment erroni");
//   } else {
//       fp = nf;   cp = nc;
//   }
//   (con || si el primer limite falla, Java NO evalua mapa[nf][nc], asi no peta el indice)
//
// FINAL: if (fp == fd && cp == cd) { System.out.println("Has guanyat"); }
//
// MONSTRUO ALEATORIO (ampliacion): import java.util.Random;  Random r = new Random();
//   int dir = r.nextInt(4);        // 0,1,2,3 -> arriba, abajo, izquierda, derecha
//   r.nextInt(5)                   // numero aleatorio de 0 a 4 (fila/columna inicial)
//   Calcular la posicion candidata como en el movimiento y moverlo SOLO si es valida.
//   Pierdes si fp == fm && cp == cm.

// =====================================================================
// FIN DE LOS APUNTES - mucha suerte!
// =====================================================================

    }
    
}
