public class Albert {

    public static void main(String[] args) {

// =====================================================================
 //                  EXAMEN RA6 - ARRAYS JAVA
 //             44 EJERCICIOS RESUELTOS Y ADAPTABLES
 // =====================================================================
 //
 // IMPORTS NECESARIOS (FUERA DEL MAIN):
 //
 // import java.util.Scanner;
 // import java.util.Arrays;
 //
 // DENTRO DEL MAIN:
 //
 // Scanner sc = new Scanner(System.in);
 //
 // ATAJOS NETBEANS:
 // Ctrl + F          = Buscar ejercicio
 // Ctrl + Shift + C  = Comentar / descomentar seleccion
 // Alt + Shift + F   = Formatear codigo
 // Alt + Shift + I   = Arreglar imports
 // sout + TAB        = System.out.println();
 //
 // IMPORTANTE:
 // Cada ejercicio es independiente.
 // Copiar solamente el ejercicio que necesites.
 // Cambiar datos, dimensiones y mensajes segun el enunciado.
 // No utilizar Arrays.deepToString.
 //
 // =====================================================================
 // INDICE - ARRAYS UNIDIMENSIONALES
 // =====================================================================
 //
 // UNI01 - Crear y mostrar array
 // UNI02 - Rellenar array por teclado
 // UNI03 - Pedir tamaño y rellenar array
 // UNI04 - Consultar una posicion
 // UNI05 - Modificar una posicion
 // UNI06 - Suma y media
 // UNI07 - Maximo, minimo y posiciones
 // UNI08 - Contar apariciones
 // UNI09 - Buscar todas las posiciones
 // UNI10 - Buscar hasta introducir -1
 // UNI11 - Contar pares, impares, positivos y negativos
 // UNI12 - Contar valores superiores a la media
 // UNI13 - Aprobados, suspendidos y porcentajes
 // UNI14 - Mostrar array al reves
 // UNI15 - Invertir realmente un array
 // UNI16 - Generar una secuencia
 // UNI17 - Ordenar de menor a mayor y al reves
 // UNI18 - Ordenar manualmente con burbuja
 // UNI19 - Ranking de puntuaciones
 // UNI20 - Ranking con nombres y puntuaciones
 // UNI21 - Copiar y comparar arrays
 // UNI22 - Unir dos arrays
 // UNI23 - Buscar palabras en String[]
 // UNI24 - Anagramas
 // UNI25 - Contar vocales y consonantes
 //
 // =====================================================================
 // INDICE - ARRAYS BIDIMENSIONALES
 // =====================================================================
 //
 // MULTI01 - Crear y mostrar matriz
 // MULTI02 - Rellenar matriz por teclado
 // MULTI03 - Consultar una posicion
 // MULTI04 - Modificar una posicion
 // MULTI05 - Mostrar una fila o columna
 // MULTI06 - Suma y media total
 // MULTI07 - Maximo y minimo con coordenadas
 // MULTI08 - Buscar todas las apariciones
 // MULTI09 - Suma y media de cada fila
 // MULTI10 - Suma y media de cada columna
 // MULTI11 - Fila con mayor suma
 // MULTI12 - Columna con mayor suma
 // MULTI13 - Diagonal principal y secundaria
 // MULTI14 - Matriz transpuesta
 // MULTI15 - Sumar dos matrices
 // MULTI16 - Buscar y cambiar caracteres
 // MULTI17 - Tabla de String y busqueda
 // MULTI18 - Notas de alumnos y asignaturas
 // MULTI19 - Mapa, movimiento y paredes
 //
 // =====================================================================
 //             PARTE 1 - ARRAYS UNIDIMENSIONALES
 // =====================================================================
 //
 //
 // =====================================================================
 // UNI01 - CREAR Y MOSTRAR UN ARRAY
 // =====================================================================
 // ENUNCIAT:
 // Crea un array amb diferents nombres enters i mostra tots els
 // seus elements en una mateixa linia.
 //
 // AJUSTES RAPIDOS:
 // int[] -> double[] para decimales.
 // Cambiar los valores entre llaves.
 // print -> println para mostrar uno debajo de otro.
 //
 // int[] arr = {4, 8, 2, 9, 5};
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.print(arr[i] + " ");
 // }
 // System.out.println();
 //
 // MOSTRAR CON CORCHETES Y COMAS: [4, 8, 2, 9, 5]
 //
 // System.out.print("[");
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.print(arr[i]);
 //     if (i < arr.length - 1) {
 //         System.out.print(", ");
 //     }
 // }
 // System.out.println("]");
 //
 //
 // =====================================================================
 // UNI02 - RELLENAR ARRAY POR TECLADO
 // =====================================================================
 // ENUNCIAT:
 // Demana 5 nombres enters a l'usuari, guarda'ls en un array
 // i mostra tots els valors introduits.
 //
 // AJUSTES RAPIDOS:
 // Cambiar 5 por la cantidad solicitada.
 // nextInt() -> nextDouble() si son decimales.
 //
 // int[] arr = new int[5];
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.println("Introdueix el valor " + (i + 1));
 //     arr[i] = sc.nextInt();
 //     sc.nextLine();
 // }
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.print(arr[i] + " ");
 // }
 // System.out.println();
 //
 //
 // =====================================================================
 // UNI03 - ARRAY DE TAMAÑO ELEGIDO POR EL USUARIO
 // =====================================================================
 // ENUNCIAT:
 // Demana quants elements vol introduir l'usuari.
 // Crea un array d'aquesta mida, omple'l i mostra'l.
 //
 // AJUSTES RAPIDOS:
 // El do while evita tamaños negativos o iguales a cero.
 // Cambiar int por double si se solicitan decimales.
 //
 // int mida;
 //
 // do {
 //     System.out.println("Quants elements vols?");
 //     mida = sc.nextInt();
 //     sc.nextLine();
 // } while (mida <= 0);
 //
 // int[] arr = new int[mida];
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.println("Valor " + (i + 1) + ":");
 //     arr[i] = sc.nextInt();
 //     sc.nextLine();
 // }
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.print(arr[i] + " ");
 // }
 // System.out.println();
 //
 //
 // =====================================================================
 // UNI04 - CONSULTAR UNA POSICION DEL ARRAY
 // =====================================================================
 // ENUNCIAT:
 // Demana una posicio i mostra el valor que hi ha.
 // Comprova que la posicio sigui correcta.
 //
 // AJUSTES RAPIDOS:
 // Esta version utiliza indices desde 0.
 // Si el usuario cuenta desde 1, hacer pos = pos - 1.
 //
 // int[] arr = {10, 20, 30, 40, 50};
 //
 // System.out.println("Introdueix una posicio:");
 // int pos = sc.nextInt();
 // sc.nextLine();
 //
 // if (pos >= 0 && pos < arr.length) {
 //     System.out.println("Valor: " + arr[pos]);
 // } else {
 //     System.out.println("Posicio incorrecta");
 // }
 //
 //
 // =====================================================================
 // UNI05 - MODIFICAR UNA POSICION
 // =====================================================================
 // ENUNCIAT:
 // Demana una posicio i un nou valor.
 // Modifica l'array i mostra el resultat.
 //
 // AJUSTES RAPIDOS:
 // El usuario introduce posiciones desde 1.
 // Restamos 1 para convertirlo a indice.
 //
 // int[] arr = {10, 20, 30, 40, 50};
 //
 // System.out.println("Quina posicio vols modificar?");
 // int pos = sc.nextInt() - 1;
 // sc.nextLine();
 //
 // if (pos >= 0 && pos < arr.length) {
 //
 //     System.out.println("Nou valor:");
 //     int valor = sc.nextInt();
 //     sc.nextLine();
 //
 //     arr[pos] = valor;
 //
 //     for (int i = 0; i < arr.length; i++) {
 //         System.out.print(arr[i] + " ");
 //     }
 //     System.out.println();
 //
 // } else {
 //     System.out.println("Posicio incorrecta");
 // }
 //
 //
 // =====================================================================
 // UNI06 - SUMA Y MEDIA ARITMETICA
 // =====================================================================
 // ENUNCIAT:
 // Calcula la suma i la mitjana de tots els elements d'un array.
 //
 // AJUSTES RAPIDOS:
 // Sirve para notas, temperaturas, precios, edades...
 // double suma permite calcular medias con decimales.
 // %.2f muestra solamente dos decimales.
 //
 // double[] arr = {5.5, 8, 3, 9, 7};
 // double suma = 0;
 //
 // for (int i = 0; i < arr.length; i++) {
 //     suma += arr[i];
 // }
 //
 // double mitjana = suma / arr.length;
 //
 // System.out.println("Suma: " + suma);
 // System.out.println("Mitjana: " + mitjana);
 // System.out.printf("Mitjana: %.2f%n", mitjana);
 //
 //
 // =====================================================================
 // UNI07 - MAXIMO, MINIMO Y SUS POSICIONES
 // =====================================================================
 // ENUNCIAT:
 // Troba el valor maxim i minim de l'array i les seves posicions.
 //
 // AJUSTES RAPIDOS:
 // Nunca inicializar maximo o minimo con 0.
 // Si pide posiciones desde 1, mostrar posMax + 1.
 // Si hay empate, esta version guarda la primera aparicion.
 //
 // int[] arr = {7, 2, 9, 4, 1, 8};
 //
 // int max = arr[0];
 // int min = arr[0];
 // int posMax = 0;
 // int posMin = 0;
 //
 // for (int i = 1; i < arr.length; i++) {
 //
 //     if (arr[i] > max) {
 //         max = arr[i];
 //         posMax = i;
 //     }
 //
 //     if (arr[i] < min) {
 //         min = arr[i];
 //         posMin = i;
 //     }
 // }
 //
 // System.out.println("Maxim: " + max);
 // System.out.println("Posicio maxim: " + posMax);
 // System.out.println("Minim: " + min);
 // System.out.println("Posicio minim: " + posMin);
 //
 //
 // =====================================================================
 // UNI08 - CONTAR CUANTAS VECES APARECE UN VALOR
 // =====================================================================
 // ENUNCIAT:
 // Demana un nombre i indica quantes vegades apareix a l'array.
 //
 // AJUSTES RAPIDOS:
 // == num -> cuenta coincidencias exactas.
 // > num  -> cuenta valores superiores.
 // < num  -> cuenta valores inferiores.
 //
 // int[] arr = {4, 7, 2, 7, 9, 7};
 //
 // System.out.println("Quin nombre busques?");
 // int num = sc.nextInt();
 // sc.nextLine();
 //
 // int cont = 0;
 //
 // for (int i = 0; i < arr.length; i++) {
 //     if (arr[i] == num) {
 //         cont++;
 //     }
 // }
 //
 // System.out.println("Apareix " + cont + " vegades");
 //
 // if (cont == 0) {
 //     System.out.println("El nombre no existeix");
 // }
 //
 //
 // =====================================================================
 // UNI09 - BUSCAR TODAS LAS POSICIONES DE UN VALOR
 // =====================================================================
 // ENUNCIAT:
 // Demana un nombre i mostra totes les posicions on apareix.
 // Si no existeix, mostra un missatge.
 //
 // AJUSTES RAPIDOS:
 // i = indice desde 0.
 // i + 1 = posicion desde 1.
 // Si solo pide la primera coincidencia, añadir break.
 //
 // int[] arr = {3, 5, 7, 5, 2, 5};
 //
 // System.out.println("Quin nombre busques?");
 // int num = sc.nextInt();
 // sc.nextLine();
 //
 // boolean trobat = false;
 //
 // for (int i = 0; i < arr.length; i++) {
 //     if (arr[i] == num) {
 //         System.out.println("Trobat a la posicio " + i);
 //         trobat = true;
 //     }
 // }
 //
 // if (!trobat) {
 //     System.out.println("No existeix");
 // }
 //
 //
 // =====================================================================
 // UNI10 - BUSQUEDA REPETIDA HASTA INTRODUCIR -1
 // =====================================================================
 // ENUNCIAT:
 // Demana nombres i comprova si existeixen dins l'array.
 // El programa acaba quan l'usuari introdueix -1.
 //
 // AJUSTES RAPIDOS:
 // Cambiar -1 por 0 u otro valor de salida.
 // El boolean debe reiniciarse en cada nueva busqueda.
 //
 // int[] arr = {4, 8, 2, 9, 5};
 // int num;
 //
 // do {
 //
 //     System.out.println("Nombre a cercar (-1 per sortir):");
 //     num = sc.nextInt();
 //     sc.nextLine();
 //
 //     if (num != -1) {
 //
 //         boolean trobat = false;
 //
 //         for (int i = 0; i < arr.length; i++) {
 //             if (arr[i] == num) {
 //                 trobat = true;
 //             }
 //         }
 //
 //         if (trobat) {
 //             System.out.println("Hi es");
 //         } else {
 //             System.out.println("No hi es");
 //         }
 //     }
 //
 // } while (num != -1);
 //
 //
 // =====================================================================
 // UNI11 - PARES, IMPARES, POSITIVOS, NEGATIVOS Y CEROS
 // =====================================================================
 // ENUNCIAT:
 // Compta els nombres parells, senars, positius,
 // negatius i zeros que hi ha a l'array.
 //
 // AJUSTES RAPIDOS:
 // % 2 == 0 -> divisible entre 2.
 // % 3 == 0 -> divisible entre 3.
 // % 5 == 0 -> divisible entre 5.
 //
 // int[] arr = {-4, 3, 0, 8, -7, 2, 5};
 //
 // int parells = 0;
 // int senars = 0;
 // int positius = 0;
 // int negatius = 0;
 // int zeros = 0;
 //
 // for (int i = 0; i < arr.length; i++) {
 //
 //     if (arr[i] % 2 == 0) {
 //         parells++;
 //     } else {
 //         senars++;
 //     }
 //
 //     if (arr[i] > 0) {
 //         positius++;
 //     } else if (arr[i] < 0) {
 //         negatius++;
 //     } else {
 //         zeros++;
 //     }
 // }
 //
 // System.out.println("Parells: " + parells);
 // System.out.println("Senars: " + senars);
 // System.out.println("Positius: " + positius);
 // System.out.println("Negatius: " + negatius);
 // System.out.println("Zeros: " + zeros);
 //
 //
 // =====================================================================
 // UNI12 - VALORES SUPERIORES E INFERIORES A LA MEDIA
 // =====================================================================
 // ENUNCIAT:
 // Calcula la mitjana i indica quants elements estan
 // per sobre, per sota o son iguals a la mitjana.
 //
 // AJUSTES RAPIDOS:
 // Primero calcular media y despues recorrer otra vez.
 // Añadir System.out.println(arr[i]) para mostrar los valores.
 //
 // int[] arr = {4, 8, 2, 9, 5};
 // int suma = 0;
 //
 // for (int i = 0; i < arr.length; i++) {
 //     suma += arr[i];
 // }
 //
 // double mitjana = suma / (double) arr.length;
 //
 // int superiors = 0;
 // int inferiors = 0;
 // int iguals = 0;
 //
 // for (int i = 0; i < arr.length; i++) {
 //     if (arr[i] > mitjana) {
 //         superiors++;
 //     } else if (arr[i] < mitjana) {
 //         inferiors++;
 //     } else {
 //         iguals++;
 //     }
 // }
 //
 // System.out.println("Mitjana: " + mitjana);
 // System.out.println("Superiors: " + superiors);
 // System.out.println("Inferiors: " + inferiors);
 // System.out.println("Iguals: " + iguals);
 //
 //
 // =====================================================================
 // UNI13 - APROBADOS, SUSPENDIDOS Y PORCENTAJES
 // =====================================================================
 // ENUNCIAT:
 // Calcula quants alumnes han aprovat i suspes.
 // Mostra els percentatges corresponents.
 //
 // AJUSTES RAPIDOS:
 // Cambiar 5 por la nota minima solicitada.
 // Para porcentajes: cantidad * 100.0 / total.
 //
 // double[] notes = {3, 5.5, 8, 9, 4, 7, 2};
 //
 // int aprovats = 0;
 // int suspesos = 0;
 //
 // for (int i = 0; i < notes.length; i++) {
 //     if (notes[i] >= 5) {
 //         aprovats++;
 //     } else {
 //         suspesos++;
 //     }
 // }
 //
 // double percentA = aprovats * 100.0 / notes.length;
 // double percentS = suspesos * 100.0 / notes.length;
 //
 // System.out.println("Aprovats: " + aprovats);
 // System.out.println("Suspesos: " + suspesos);
 // System.out.println("Percentatge aprovats: " + percentA + "%");
 // System.out.println("Percentatge suspesos: " + percentS + "%");
 //
 //
 // =====================================================================
 // UNI14 - MOSTRAR ARRAY AL REVES
 // =====================================================================
 // ENUNCIAT:
 // Mostra els elements de l'array en ordre invers.
 //
 // AJUSTES RAPIDOS:
 // No modifica el array original.
 // Empieza en length - 1 y termina en 0.
 //
 // int[] arr = {1, 2, 3, 4, 5};
 //
 // for (int i = arr.length - 1; i >= 0; i--) {
 //     System.out.print(arr[i] + " ");
 // }
 // System.out.println();
 //
 //
 // =====================================================================
 // UNI15 - INVERTIR REALMENTE EL ARRAY
 // =====================================================================
 // ENUNCIAT:
 // Inverteix l'ordre dels elements de l'array.
 //
 // AJUSTES RAPIDOS:
 // Este ejercicio SI modifica el array.
 // Solo recorrer hasta la mitad para no invertirlo dos veces.
 //
 // int[] arr = {1, 2, 3, 4, 5};
 //
 // for (int i = 0; i < arr.length / 2; i++) {
 //
 //     int aux = arr[i];
 //     arr[i] = arr[arr.length - 1 - i];
 //     arr[arr.length - 1 - i] = aux;
 // }
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.print(arr[i] + " ");
 // }
 // System.out.println();
 //
 //
 // =====================================================================
 // UNI16 - GENERAR UNA SECUENCIA AUTOMATICAMENTE
 // =====================================================================
 // ENUNCIAT:
 // Crea un array de 10 elements on cada valor sigui
 // el doble de l'anterior. El primer valor es 1.
 //
 // AJUSTES RAPIDOS:
 // * 2 -> doble del anterior.
 // * 3 -> triple del anterior.
 // + 2 -> aumenta de dos en dos.
 // - 1 -> disminuye de uno en uno.
 // arr[i] = i + 1 -> numeros del 1 al tamaño.
 // arr[i] = (i + 1) * 2 -> numeros pares desde 2.
 //
 // int[] arr = new int[10];
 // arr[0] = 1;
 //
 // for (int i = 1; i < arr.length; i++) {
 //     arr[i] = arr[i - 1] * 2;
 // }
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.print(arr[i] + " ");
 // }
 // System.out.println();
 //
 //
 // =====================================================================
 // UNI17 - ORDENAR DE MENOR A MAYOR Y DE MAYOR A MENOR
 // =====================================================================
 // ENUNCIAT:
 // Ordena els elements de menor a major i mostra'ls.
 // Despres mostra'ls de major a menor.
 //
 // AJUSTES RAPIDOS:
 // Necesita import java.util.Arrays;
 // Arrays.sort modifica el orden original.
 // Sirve para int, double, char y String.
 //
 // int[] arr = {9, 2, 7, 1, 5};
 //
 // Arrays.sort(arr);
 //
 // System.out.println("De menor a major:");
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.print(arr[i] + " ");
 // }
 // System.out.println();
 //
 // System.out.println("De major a menor:");
 //
 // for (int i = arr.length - 1; i >= 0; i--) {
 //     System.out.print(arr[i] + " ");
 // }
 // System.out.println();
 //
 //
 // =====================================================================
 // UNI18 - ORDENAR MANUALMENTE SIN ARRAYS.SORT
 // =====================================================================
 // ENUNCIAT:
 // Ordena l'array mitjancant l'algorisme de la bombolla.
 //
 // AJUSTES RAPIDOS:
 // arr[j] > arr[j + 1] -> menor a mayor.
 // arr[j] < arr[j + 1] -> mayor a menor.
 // No necesita importar Arrays.
 //
 // int[] arr = {8, 3, 9, 2, 1};
 //
 // for (int i = 0; i < arr.length - 1; i++) {
 //
 //     for (int j = 0; j < arr.length - 1 - i; j++) {
 //
 //         if (arr[j] > arr[j + 1]) {
 //
 //             int aux = arr[j];
 //             arr[j] = arr[j + 1];
 //             arr[j + 1] = aux;
 //         }
 //     }
 // }
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.print(arr[i] + " ");
 // }
 // System.out.println();
 //
 //
 // =====================================================================
 // UNI19 - RANKING DE PUNTUACIONES
 // =====================================================================
 // ENUNCIAT:
 // Mostra un ranking de puntuacions de major a menor.
 //
 // AJUSTES RAPIDOS:
 // Para tiempos de carrera, mostrar de menor a mayor.
 // Si solo pide los 3 mejores, limitar el recorrido a 3.
 //
 // int[] punts = {120, 450, 80, 920, 310, 600};
 //
 // Arrays.sort(punts);
 //
 // int posicio = 1;
 //
 // for (int i = punts.length - 1; i >= 0; i--) {
 //     System.out.println(posicio + ". " + punts[i]);
 //     posicio++;
 // }
 //
 //
 // =====================================================================
 // UNI20 - RANKING CON NOMBRES Y PUNTUACIONES
 // =====================================================================
 // ENUNCIAT:
 // Donats els noms i puntuacions dels jugadors,
 // ordena'ls de major a menor puntuacio.
 //
 // AJUSTES RAPIDOS:
 // Dos arrays paralelos: mismo indice = misma persona.
 // Intercambiar tanto los nombres como los puntos.
 // No usar Arrays.sort solo en puntos: perderias la relacion.
 //
 // String[] noms = {"Anna", "Pau", "Marc", "Joan"};
 // int[] punts = {120, 500, 300, 800};
 //
 // for (int i = 0; i < punts.length - 1; i++) {
 //
 //     for (int j = 0; j < punts.length - 1 - i; j++) {
 //
 //         if (punts[j] < punts[j + 1]) {
 //
 //             int auxPunts = punts[j];
 //             punts[j] = punts[j + 1];
 //             punts[j + 1] = auxPunts;
 //
 //             String auxNom = noms[j];
 //             noms[j] = noms[j + 1];
 //             noms[j + 1] = auxNom;
 //         }
 //     }
 // }
 //
 // for (int i = 0; i < punts.length; i++) {
 //     System.out.println((i + 1) + ". " + noms[i]
 //             + " - " + punts[i]);
 // }
 //
 //
 // =====================================================================
 // UNI21 - COPIAR Y COMPARAR DOS ARRAYS
 // =====================================================================
 // ENUNCIAT:
 // Copia un array en un altre i comprova si son iguals.
 //
 // AJUSTES RAPIDOS:
 // b = a NO copia los valores.
 // Para comparar String usar .equals().
 // Se comprueba tamaño y contenido.
 //
 // int[] a = {1, 2, 3, 4, 5};
 // int[] b = new int[a.length];
 //
 // for (int i = 0; i < a.length; i++) {
 //     b[i] = a[i];
 // }
 //
 // boolean iguals = a.length == b.length;
 //
 // if (iguals) {
 //
 //     for (int i = 0; i < a.length; i++) {
 //         if (a[i] != b[i]) {
 //             iguals = false;
 //         }
 //     }
 // }
 //
 // if (iguals) {
 //     System.out.println("Son iguals");
 // } else {
 //     System.out.println("Son diferents");
 // }
 //
 //
 // =====================================================================
 // UNI22 - UNIR DOS ARRAYS EN UNO NUEVO
 // =====================================================================
 // ENUNCIAT:
 // Uneix els elements de dos arrays en un tercer array.
 //
 // AJUSTES RAPIDOS:
 // El nuevo tamaño es a.length + b.length.
 // El segundo array empieza donde termina el primero.
 //
 // int[] a = {1, 2, 3};
 // int[] b = {4, 5, 6, 7};
 // int[] c = new int[a.length + b.length];
 //
 // for (int i = 0; i < a.length; i++) {
 //     c[i] = a[i];
 // }
 //
 // for (int i = 0; i < b.length; i++) {
 //     c[a.length + i] = b[i];
 // }
 //
 // for (int i = 0; i < c.length; i++) {
 //     System.out.print(c[i] + " ");
 // }
 // System.out.println();
 //
 //
 // =====================================================================
 // UNI23 - BUSCAR PALABRAS EN UN ARRAY STRING
 // =====================================================================
 // ENUNCIAT:
 // Demana un nom i indica si existeix dins l'array
 // i en quines posicions apareix.
 //
 // AJUSTES RAPIDOS:
 // String se compara con .equals().
 // equalsIgnoreCase ignora mayusculas y minusculas.
 // Para rellenar por teclado: arr[i] = sc.nextLine();
 //
 // String[] noms = {"Anna", "Pau", "Marc", "Anna"};
 //
 // System.out.println("Quin nom busques?");
 // String nom = sc.nextLine();
 //
 // int cont = 0;
 //
 // for (int i = 0; i < noms.length; i++) {
 //
 //     if (noms[i].equalsIgnoreCase(nom)) {
 //         System.out.println("Trobat a la posicio " + i);
 //         cont++;
 //     }
 // }
 //
 // if (cont == 0) {
 //     System.out.println("No existeix");
 // } else {
 //     System.out.println("Apareix " + cont + " vegades");
 // }
 //
 //
 // =====================================================================
 // UNI24 - COMPROBAR SI DOS PALABRAS SON ANAGRAMAS
 // =====================================================================
 // ENUNCIAT:
 // Demana dues paraules i comprova si estan formades
 // per les mateixes lletres en diferent ordre.
 //
 // EXEMPLE: roma i amor.
 //
 // AJUSTES RAPIDOS:
 // toLowerCase() ignora mayusculas.
 // toCharArray() convierte String en char[].
 // Para ignorar espacios, añadir .replace(" ", "").
 //
 // System.out.println("Primera paraula:");
 // String p1 = sc.nextLine().toLowerCase();
 //
 // System.out.println("Segona paraula:");
 // String p2 = sc.nextLine().toLowerCase();
 //
 // char[] a = p1.toCharArray();
 // char[] b = p2.toCharArray();
 //
 // Arrays.sort(a);
 // Arrays.sort(b);
 //
 // boolean iguals = a.length == b.length;
 //
 // if (iguals) {
 //     for (int i = 0; i < a.length; i++) {
 //         if (a[i] != b[i]) {
 //             iguals = false;
 //         }
 //     }
 // }
 //
 // if (iguals) {
 //     System.out.println("Son anagrames");
 // } else {
 //     System.out.println("No son anagrames");
 // }
 //
 //
 // =====================================================================
 // UNI25 - CONTAR VOCALES Y CONSONANTES
 // =====================================================================
 // ENUNCIAT:
 // Demana una paraula i compta les vocals i consonants.
 //
 // AJUSTES RAPIDOS:
 // Esta version cuenta letras basicas de la a a la z.
 // No cuenta espacios, numeros ni signos.
 // Añadir vocales acentuadas si lo pide el enunciado.
 //
 // System.out.println("Introdueix una paraula:");
 // String text = sc.nextLine().toLowerCase();
 //
 // char[] arr = text.toCharArray();
 //
 // int vocals = 0;
 // int consonants = 0;
 //
 // for (int i = 0; i < arr.length; i++) {
 //
 //     char lletra = arr[i];
 //
 //     if (lletra == 'a' || lletra == 'e'
 //             || lletra == 'i' || lletra == 'o'
 //             || lletra == 'u') {
 //
 //         vocals++;
 //
 //     } else if (lletra >= 'a' && lletra <= 'z') {
 //
 //         consonants++;
 //     }
 // }
 //
 // System.out.println("Vocals: " + vocals);
 // System.out.println("Consonants: " + consonants);
 //
 //
 // =====================================================================
 //             PARTE 2 - ARRAYS BIDIMENSIONALES
 // =====================================================================
 //
 // RECUERDA:
 //
 // arr.length    = numero de filas.
 // arr[i].length = numero de columnas de la fila i.
 // arr[i][j]     = fila i, columna j.
 //
 // Ejemplo de matriz de 3 filas y 4 columnas:
 //
 //           j=0   j=1   j=2   j=3
 //    i=0     1     2     3     4
 //    i=1     5     6     7     8
 //    i=2     9    10    11    12
 //
 // Todos los ejemplos con recorrido por columnas
 // suponen matrices rectangulares y no vacias.
 //
 //
 // =====================================================================
 // MULTI01 - CREAR Y MOSTRAR UNA MATRIZ
 // =====================================================================
 // ENUNCIAT:
 // Crea una matriu i mostra tots els elements
 // en format de taula.
 //
 // AJUSTES RAPIDOS:
 // Cambiar valores y dimensiones entre llaves.
 // \t separa las columnas con tabuladores.
 // El println() va fuera del segundo for.
 //
 // int[][] arr = {
 //     {1, 2, 3},
 //     {4, 5, 6},
 //     {7, 8, 9}
 // };
 //
 // for (int i = 0; i < arr.length; i++) {
 //     for (int j = 0; j < arr[i].length; j++) {
 //         System.out.print(arr[i][j] + "\t");
 //     }
 //     System.out.println();
 // }
 //
 //
 // =====================================================================
 // MULTI02 - RELLENAR MATRIZ POR TECLADO
 // =====================================================================
 // ENUNCIAT:
 // Demana les dimensions d'una matriu.
 // Omple-la amb els valors de l'usuari i mostra-la.
 //
 // AJUSTES RAPIDOS:
 // Si las dimensiones son fijas:
 // int[][] arr = new int[3][4];
 // Eliminar las preguntas de filas y columnas.
 //
 // int files;
 // int columnes;
 //
 // do {
 //     System.out.println("Nombre de files:");
 //     files = sc.nextInt();
 // } while (files <= 0);
 //
 // do {
 //     System.out.println("Nombre de columnes:");
 //     columnes = sc.nextInt();
 // } while (columnes <= 0);
 //
 // sc.nextLine();
 //
 // int[][] arr = new int[files][columnes];
 //
 // for (int i = 0; i < arr.length; i++) {
 //
 //     for (int j = 0; j < arr[i].length; j++) {
 //
 //         System.out.println("Fila " + (i + 1)
 //                 + ", columna " + (j + 1) + ":");
 //
 //         arr[i][j] = sc.nextInt();
 //         sc.nextLine();
 //     }
 // }
 //
 // for (int i = 0; i < arr.length; i++) {
 //     for (int j = 0; j < arr[i].length; j++) {
 //         System.out.print(arr[i][j] + "\t");
 //     }
 //     System.out.println();
 // }
 //
 //
 // =====================================================================
 // MULTI03 - CONSULTAR UNA POSICION DE LA MATRIZ
 // =====================================================================
 // ENUNCIAT:
 // Demana una fila i una columna i mostra el valor
 // que hi ha en aquella posicio.
 //
 // AJUSTES RAPIDOS:
 // Usuario cuenta desde 1, array desde 0.
 // Ultimo elemento:
 // arr[arr.length - 1][arr[arr.length - 1].length - 1]
 //
 // int[][] arr = {
 //     {1, 2, 3},
 //     {4, 5, 6},
 //     {7, 8, 9}
 // };
 //
 // System.out.println("Fila:");
 // int f = sc.nextInt() - 1;
 //
 // System.out.println("Columna:");
 // int c = sc.nextInt() - 1;
 // sc.nextLine();
 //
 // if (f >= 0 && f < arr.length
 //         && c >= 0 && c < arr[f].length) {
 //
 //     System.out.println("Valor: " + arr[f][c]);
 //
 // } else {
 //     System.out.println("Posicio incorrecta");
 // }
 //
 //
 // =====================================================================
 // MULTI04 - MODIFICAR UNA POSICION
 // =====================================================================
 // ENUNCIAT:
 // Demana una fila, una columna i un nou valor.
 // Modifica la matriu i mostra el resultat.
 //
 // AJUSTES RAPIDOS:
 // Para char: char valor = sc.nextLine().charAt(0);
 // Para String: String valor = sc.nextLine();
 // Cambiar tambien el tipo de la matriz.
 //
 // int[][] arr = {
 //     {1, 2, 3},
 //     {4, 5, 6},
 //     {7, 8, 9}
 // };
 //
 // System.out.println("Fila:");
 // int f = sc.nextInt() - 1;
 //
 // System.out.println("Columna:");
 // int c = sc.nextInt() - 1;
 // sc.nextLine();
 //
 // if (f >= 0 && f < arr.length
 //         && c >= 0 && c < arr[f].length) {
 //
 //     System.out.println("Nou valor:");
 //     int valor = sc.nextInt();
 //     sc.nextLine();
 //
 //     arr[f][c] = valor;
 //
 //     for (int i = 0; i < arr.length; i++) {
 //         for (int j = 0; j < arr[i].length; j++) {
 //             System.out.print(arr[i][j] + "\t");
 //         }
 //         System.out.println();
 //     }
 //
 // } else {
 //     System.out.println("Posicio incorrecta");
 // }
 //
 //
 // =====================================================================
 // MULTI05 - MOSTRAR UNA FILA O UNA COLUMNA
 // =====================================================================
 // ENUNCIAT:
 // Mostra tots els elements de la segona fila
 // i tots els elements de la primera columna.
 //
 // AJUSTES RAPIDOS:
 // Primera fila = 0.
 // Segunda fila = 1.
 // Tercera fila = 2.
 // En una fila cambia j, en una columna cambia i.
 //
 // int[][] arr = {
 //     {1, 2, 3},
 //     {4, 5, 6},
 //     {7, 8, 9}
 // };
 //
 // int fila = 1;
 // int columna = 0;
 //
 // System.out.println("Segona fila:");
 //
 // for (int j = 0; j < arr[fila].length; j++) {
 //     System.out.print(arr[fila][j] + " ");
 // }
 // System.out.println();
 //
 // System.out.println("Primera columna:");
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.println(arr[i][columna]);
 // }
 //
 //
 // =====================================================================
 // MULTI06 - SUMA Y MEDIA DE TODA LA MATRIZ
 // =====================================================================
 // ENUNCIAT:
 // Calcula la suma i la mitjana de tots els elements.
 //
 // AJUSTES RAPIDOS:
 // Cambiar int por double si hay decimales.
 // cont cuenta las casillas, NO las filas.
 // Para contar solo ciertos valores, utilizar un if.
 //
 // int[][] arr = {
 //     {1, 2, 3},
 //     {4, 5, 6},
 //     {7, 8, 9}
 // };
 //
 // int suma = 0;
 // int cont = 0;
 //
 // for (int i = 0; i < arr.length; i++) {
 //     for (int j = 0; j < arr[i].length; j++) {
 //         suma += arr[i][j];
 //         cont++;
 //     }
 // }
 //
 // double mitjana = suma / (double) cont;
 //
 // System.out.println("Suma: " + suma);
 // System.out.println("Mitjana: " + mitjana);
 //
 //
 // =====================================================================
 // MULTI07 - MAXIMO, MINIMO Y COORDENADAS
 // =====================================================================
 // ENUNCIAT:
 // Troba el valor maxim i minim de la matriu
 // i indica la fila i columna de cadascun.
 //
 // AJUSTES RAPIDOS:
 // Inicializar max y min con arr[0][0].
 // Si solo pide maximo, eliminar todo lo relacionado con min.
 // Mostrar + 1 si el usuario cuenta desde 1.
 //
 // int[][] arr = {
 //     {5, 2, 3},
 //     {4, 9, 6},
 //     {7, 8, 1}
 // };
 //
 // int max = arr[0][0];
 // int min = arr[0][0];
 //
 // int fMax = 0;
 // int cMax = 0;
 // int fMin = 0;
 // int cMin = 0;
 //
 // for (int i = 0; i < arr.length; i++) {
 //
 //     for (int j = 0; j < arr[i].length; j++) {
 //
 //         if (arr[i][j] > max) {
 //             max = arr[i][j];
 //             fMax = i;
 //             cMax = j;
 //         }
 //
 //         if (arr[i][j] < min) {
 //             min = arr[i][j];
 //             fMin = i;
 //             cMin = j;
 //         }
 //     }
 // }
 //
 // System.out.println("Maxim: " + max);
 // System.out.println("Fila: " + (fMax + 1));
 // System.out.println("Columna: " + (cMax + 1));
 //
 // System.out.println("Minim: " + min);
 // System.out.println("Fila: " + (fMin + 1));
 // System.out.println("Columna: " + (cMin + 1));
 //
 //
 // =====================================================================
 // MULTI08 - BUSCAR TODAS LAS APARICIONES DE UN VALOR
 // =====================================================================
 // ENUNCIAT:
 // Demana un nombre i mostra totes les posicions
 // on apareix dins la matriu.
 //
 // AJUSTES RAPIDOS:
 // == valor -> buscar coincidencias.
 // > valor -> buscar superiores.
 // Para pares: arr[i][j] % 2 == 0.
 // Para String utilizar equals().
 //
 // int[][] arr = {
 //     {1, 2, 3},
 //     {4, 2, 6},
 //     {2, 8, 9}
 // };
 //
 // System.out.println("Quin valor busques?");
 // int valor = sc.nextInt();
 // sc.nextLine();
 //
 // int cont = 0;
 //
 // for (int i = 0; i < arr.length; i++) {
 //
 //     for (int j = 0; j < arr[i].length; j++) {
 //
 //         if (arr[i][j] == valor) {
 //
 //             System.out.println("Fila " + (i + 1)
 //                     + ", columna " + (j + 1));
 //             cont++;
 //         }
 //     }
 // }
 //
 // if (cont == 0) {
 //     System.out.println("No existeix");
 // } else {
 //     System.out.println("Apareix " + cont + " vegades");
 // }
 //
 //
 // =====================================================================
 // MULTI09 - SUMA Y MEDIA DE CADA FILA
 // =====================================================================
 // ENUNCIAT:
 // Calcula la suma i la mitjana de cada fila.
 //
 // AJUSTES RAPIDOS:
 // sumaFila = 0 DENTRO del primer for.
 // Sirve para notas de cada alumno, ventas por tienda...
 // La media se divide entre el numero de columnas.
 //
 // int[][] arr = {
 //     {1, 2, 3},
 //     {4, 5, 6},
 //     {7, 8, 9}
 // };
 //
 // for (int i = 0; i < arr.length; i++) {
 //
 //     int sumaFila = 0;
 //
 //     for (int j = 0; j < arr[i].length; j++) {
 //         sumaFila += arr[i][j];
 //     }
 //
 //     double mitjana = sumaFila / (double) arr[i].length;
 //
 //     System.out.println("Fila " + (i + 1));
 //     System.out.println("Suma: " + sumaFila);
 //     System.out.println("Mitjana: " + mitjana);
 // }
 //
 //
 // =====================================================================
 // MULTI10 - SUMA Y MEDIA DE CADA COLUMNA
 // =====================================================================
 // ENUNCIAT:
 // Calcula la suma i la mitjana de cada columna.
 //
 // AJUSTES RAPIDOS:
 // Primero recorrer columnas (j).
 // Despues recorrer filas (i).
 // La media se divide entre el numero de filas.
 //
 // int[][] arr = {
 //     {1, 2, 3},
 //     {4, 5, 6},
 //     {7, 8, 9}
 // };
 //
 // for (int j = 0; j < arr[0].length; j++) {
 //
 //     int sumaColumna = 0;
 //
 //     for (int i = 0; i < arr.length; i++) {
 //         sumaColumna += arr[i][j];
 //     }
 //
 //     double mitjana = sumaColumna / (double) arr.length;
 //
 //     System.out.println("Columna " + (j + 1));
 //     System.out.println("Suma: " + sumaColumna);
 //     System.out.println("Mitjana: " + mitjana);
 // }
 //
 //
 // =====================================================================
 // MULTI11 - FILA CON MAYOR SUMA
 // =====================================================================
 // ENUNCIAT:
 // Calcula la suma de cada fila i indica quina
 // te la suma mes alta.
 //
 // AJUSTES RAPIDOS:
 // > para mayor.
 // < para menor.
 // i == 0 inicializa con la primera suma real.
 // Para comparar medias, usar double y dividir.
 //
 // int[][] arr = {
 //     {1, 2, 3},
 //     {8, 9, 6},
 //     {4, 5, 2}
 // };
 //
 // int maxSuma = 0;
 // int millorFila = 0;
 //
 // for (int i = 0; i < arr.length; i++) {
 //
 //     int suma = 0;
 //
 //     for (int j = 0; j < arr[i].length; j++) {
 //         suma += arr[i][j];
 //     }
 //
 //     if (i == 0 || suma > maxSuma) {
 //         maxSuma = suma;
 //         millorFila = i;
 //     }
 // }
 //
 // System.out.println("Millor fila: " + (millorFila + 1));
 // System.out.println("Suma: " + maxSuma);
 //
 //
 // =====================================================================
 // MULTI12 - COLUMNA CON MAYOR SUMA
 // =====================================================================
 // ENUNCIAT:
 // Calcula la suma de cada columna i indica quina
 // te la suma mes alta.
 //
 // AJUSTES RAPIDOS:
 // Cambiar > por < para la columna con menor suma.
 // Sirve para comparar ventas, asignaturas, meses...
 //
 // int[][] arr = {
 //     {1, 8, 3},
 //     {4, 9, 6},
 //     {2, 7, 5}
 // };
 //
 // int maxSuma = 0;
 // int millorColumna = 0;
 //
 // for (int j = 0; j < arr[0].length; j++) {
 //
 //     int suma = 0;
 //
 //     for (int i = 0; i < arr.length; i++) {
 //         suma += arr[i][j];
 //     }
 //
 //     if (j == 0 || suma > maxSuma) {
 //         maxSuma = suma;
 //         millorColumna = j;
 //     }
 // }
 //
 // System.out.println("Millor columna: " + (millorColumna + 1));
 // System.out.println("Suma: " + maxSuma);
 //
 //
 // =====================================================================
 // MULTI13 - DIAGONAL PRINCIPAL Y SECUNDARIA
 // =====================================================================
 // ENUNCIAT:
 // Mostra els elements de les dues diagonals
 // d'una matriu quadrada i calcula les seves sumes.
 //
 // AJUSTES RAPIDOS:
 // Solo para matrices cuadradas (3x3, 4x4, 5x5...).
 // Diagonal principal: arr[i][i].
 // Diagonal secundaria: arr[i][arr.length - 1 - i].
 //
 // int[][] arr = {
 //     {1, 2, 3},
 //     {4, 5, 6},
 //     {7, 8, 9}
 // };
 //
 // int sumaPrincipal = 0;
 // int sumaSecundaria = 0;
 //
 // System.out.println("Diagonal principal:");
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.print(arr[i][i] + " ");
 //     sumaPrincipal += arr[i][i];
 // }
 // System.out.println();
 //
 // System.out.println("Diagonal secundaria:");
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.print(arr[i][arr.length - 1 - i] + " ");
 //     sumaSecundaria += arr[i][arr.length - 1 - i];
 // }
 // System.out.println();
 //
 // System.out.println("Suma principal: " + sumaPrincipal);
 // System.out.println("Suma secundaria: " + sumaSecundaria);
 //
 //
 // =====================================================================
 // MULTI14 - MATRIZ TRANSPUESTA
 // =====================================================================
 // ENUNCIAT:
 // Crea una nova matriu intercanviant les files
 // per les columnes de la matriu original.
 //
 // EJEMPLO:
 // 1 2 3       1 4
 // 4 5 6  -->  2 5
 //             3 6
 //
 // AJUSTES RAPIDOS:
 // Una matriz 2x3 se convierte en 3x2.
 // transposada[j][i] = arr[i][j].
 //
 // int[][] arr = {
 //     {1, 2, 3},
 //     {4, 5, 6}
 // };
 //
 // int[][] transposada = new int[arr[0].length][arr.length];
 //
 // for (int i = 0; i < arr.length; i++) {
 //     for (int j = 0; j < arr[i].length; j++) {
 //         transposada[j][i] = arr[i][j];
 //     }
 // }
 //
 // for (int i = 0; i < transposada.length; i++) {
 //     for (int j = 0; j < transposada[i].length; j++) {
 //         System.out.print(transposada[i][j] + "\t");
 //     }
 //     System.out.println();
 // }
 //
 //
 // =====================================================================
 // MULTI15 - SUMAR DOS MATRICES
 // =====================================================================
 // ENUNCIAT:
 // Suma dues matrius de les mateixes dimensions
 // i guarda el resultat en una tercera matriu.
 //
 // AJUSTES RAPIDOS:
 // + para sumar.
 // - para restar.
 // * para multiplicar elemento a elemento.
 // No confundir con multiplicacion matricial.
 // Las matrices deben tener las mismas dimensiones.
 //
 // int[][] a = {
 //     {1, 2},
 //     {3, 4}
 // };
 //
 // int[][] b = {
 //     {5, 6},
 //     {7, 8}
 // };
 //
 // int[][] resultat = new int[a.length][a[0].length];
 //
 // for (int i = 0; i < a.length; i++) {
 //     for (int j = 0; j < a[i].length; j++) {
 //         resultat[i][j] = a[i][j] + b[i][j];
 //     }
 // }
 //
 // for (int i = 0; i < resultat.length; i++) {
 //     for (int j = 0; j < resultat[i].length; j++) {
 //         System.out.print(resultat[i][j] + "\t");
 //     }
 //     System.out.println();
 // }
 //
 //
 // =====================================================================
 // MULTI16 - BUSCAR Y SUSTITUIR CARACTERES
 // =====================================================================
 // ENUNCIAT:
 // Demana una lletra i una nova lletra.
 // Substitueix totes les aparicions de la primera
 // per la segona i mostra la matriu.
 //
 // AJUSTES RAPIDOS:
 // char utiliza comillas simples.
 // char se compara con ==.
 // Para solo buscar, eliminar arr[i][j] = nova.
 //
 // char[][] arr = {
 //     {'a', 'b', 'c'},
 //     {'a', 'd', 'a'},
 //     {'e', 'f', 'g'}
 // };
 //
 // System.out.println("Quina lletra busques?");
 // char buscada = sc.next().charAt(0);
 //
 // System.out.println("Nova lletra:");
 // char nova = sc.next().charAt(0);
 // sc.nextLine();
 //
 // int cont = 0;
 //
 // for (int i = 0; i < arr.length; i++) {
 //
 //     for (int j = 0; j < arr[i].length; j++) {
 //
 //         if (arr[i][j] == buscada) {
 //
 //             arr[i][j] = nova;
 //             cont++;
 //
 //             System.out.println("Canvi a fila " + (i + 1)
 //                     + ", columna " + (j + 1));
 //         }
 //     }
 // }
 //
 // if (cont == 0) {
 //     System.out.println("La lletra no existeix");
 // }
 //
 // for (int i = 0; i < arr.length; i++) {
 //     for (int j = 0; j < arr[i].length; j++) {
 //         System.out.print(arr[i][j] + " ");
 //     }
 //     System.out.println();
 // }
 //
 //
 // =====================================================================
 // MULTI17 - TABLA DE STRING Y BUSQUEDA DE PALABRAS
 // =====================================================================
 // ENUNCIAT:
 // Crea una matriu de fruites de 2x3.
 // Omple-la per teclat, mostra-la i demana una fruita
 // per comprovar si existeix.
 //
 // AJUSTES RAPIDOS:
 // Sirve para nombres, productos, ciudades, colores...
 // String se compara con equals, nunca con ==.
 // nextLine permite introducir palabras con espacios.
 //
 // String[][] arr = new String[2][3];
 //
 // for (int i = 0; i < arr.length; i++) {
 //
 //     for (int j = 0; j < arr[i].length; j++) {
 //
 //         System.out.println("Fila " + (i + 1)
 //                 + ", columna " + (j + 1) + ":");
 //
 //         arr[i][j] = sc.nextLine();
 //     }
 // }
 //
 // for (int i = 0; i < arr.length; i++) {
 //     for (int j = 0; j < arr[i].length; j++) {
 //         System.out.print(arr[i][j] + "\t");
 //     }
 //     System.out.println();
 // }
 //
 // System.out.println("Quina fruita busques?");
 // String buscada = sc.nextLine();
 //
 // boolean trobat = false;
 //
 // for (int i = 0; i < arr.length; i++) {
 //
 //     for (int j = 0; j < arr[i].length; j++) {
 //
 //         if (arr[i][j].equalsIgnoreCase(buscada)) {
 //
 //             System.out.println("Fila " + (i + 1)
 //                     + ", columna " + (j + 1));
 //
 //             trobat = true;
 //         }
 //     }
 // }
 //
 // if (!trobat) {
 //     System.out.println("No existeix");
 // }
 //
 //
 // =====================================================================
 // MULTI18 - NOTAS DE ALUMNOS Y ASIGNATURAS
 // =====================================================================
 // ENUNCIAT:
 // Donada una matriu de notes, calcula la mitjana
 // de cada alumne, la de cada assignatura, la mitjana
 // general i indica quin alumne te la millor mitjana.
 //
 // AJUSTES RAPIDOS:
 // Filas = alumnos.
 // Columnas = asignaturas.
 // Se puede adaptar a ventas, temperaturas, puntuaciones...
 // Este ejercicio combina muchos patrones del examen.
 //
 // String[] alumnes = {"Anna", "Pau", "Marc"};
 // String[] assignatures = {"Mates", "Java", "Angles"};
 //
 // double[][] notes = {
 //     {5, 8, 7},
 //     {9, 7, 8},
 //     {4, 6, 5}
 // };
 //
 // double sumaTotal = 0;
 // int totalNotes = 0;
 // double millorMitjana = 0;
 // int millorAlumne = 0;
 //
 // // MEDIA DE CADA ALUMNO
 //
 // for (int i = 0; i < notes.length; i++) {
 //
 //     double sumaFila = 0;
 //
 //     for (int j = 0; j < notes[i].length; j++) {
 //
 //         sumaFila += notes[i][j];
 //         sumaTotal += notes[i][j];
 //         totalNotes++;
 //     }
 //
 //     double mitjana = sumaFila / notes[i].length;
 //
 //     System.out.println(alumnes[i] + ": " + mitjana);
 //
 //     if (i == 0 || mitjana > millorMitjana) {
 //         millorMitjana = mitjana;
 //         millorAlumne = i;
 //     }
 // }
 //
 // // MEDIA DE CADA ASIGNATURA
 //
 // for (int j = 0; j < notes[0].length; j++) {
 //
 //     double sumaColumna = 0;
 //
 //     for (int i = 0; i < notes.length; i++) {
 //         sumaColumna += notes[i][j];
 //     }
 //
 //     double mitjana = sumaColumna / notes.length;
 //
 //     System.out.println(assignatures[j] + ": " + mitjana);
 // }
 //
 // // MEDIA GENERAL Y MEJOR ALUMNO
 //
 // double mitjanaGeneral = sumaTotal / totalNotes;
 //
 // System.out.println("Mitjana general: " + mitjanaGeneral);
 // System.out.println("Millor alumne: " + alumnes[millorAlumne]);
 // System.out.println("Millor mitjana: " + millorMitjana);
 //
 //
 // =====================================================================
 // MULTI19 - MAPA, MOVIMIENTO Y PAREDES
 // =====================================================================
 // ENUNCIAT:
 // Crea un mapa on X representa una paret i - una casella lliure.
 // Mou el jugador amb W, A, S i D fins arribar al desti.
 // No es pot sortir del mapa ni travessar parets.
 //
 // AJUSTES RAPIDOS:
 // fp = fila jugador.
 // cp = columna jugador.
 // fd = fila destino.
 // cd = columna destino.
 // nf y nc = nueva posicion candidata.
 // Cambiar mapa y coordenadas iniciales segun el enunciado.
 // No utiliza Random.
 //
 // char[][] mapa = {
 //     {'-', '-', '-', '-', '-'},
 //     {'-', '-', '-', 'X', 'X'},
 //     {'-', 'X', '-', '-', '-'},
 //     {'X', '-', '-', '-', '-'},
 //     {'-', '-', 'X', 'X', '-'}
 // };
 //
 // int fp = 0;
 // int cp = 0;
 //
 // int fd = 4;
 // int cd = 4;
 //
 // String mov = "";
 //
 // while ((fp != fd || cp != cd) && !mov.equals("q")) {
 //
 //     // MOSTRAR GUIA DE COLUMNAS
 //
 //     System.out.print("  ");
 //
 //     for (int j = 0; j < mapa[0].length; j++) {
 //         System.out.print((j + 1) + " ");
 //     }
 //     System.out.println();
 //
 //     // MOSTRAR MAPA
 //
 //     for (int i = 0; i < mapa.length; i++) {
 //
 //         System.out.print((i + 1) + " ");
 //
 //         for (int j = 0; j < mapa[i].length; j++) {
 //
 //             if (i == fp && j == cp) {
 //                 System.out.print("P ");
 //             } else if (i == fd && j == cd) {
 //                 System.out.print("D ");
 //             } else {
 //                 System.out.print(mapa[i][j] + " ");
 //             }
 //         }
 //         System.out.println();
 //     }
 //
 //     // PEDIR MOVIMIENTO
 //
 //     System.out.println("Moviment (w/a/s/d/q):");
 //     mov = sc.nextLine().toLowerCase();
 //
 //     int nf = fp;
 //     int nc = cp;
 //     boolean movimentValid = true;
 //
 //     switch (mov) {
 //
 //         case "w":
 //             nf--;
 //             break;
 //
 //         case "s":
 //             nf++;
 //             break;
 //
 //         case "a":
 //             nc--;
 //             break;
 //
 //         case "d":
 //             nc++;
 //             break;
 //
 //         case "q":
 //             movimentValid = false;
 //             break;
 //
 //         default:
 //             System.out.println("Moviment desconegut");
 //             movimentValid = false;
 //     }
 //
 //     // VALIDAR LIMITES Y PAREDES
 //
 //     if (movimentValid) {
 //
 //         if (nf < 0 || nf >= mapa.length
 //                 || nc < 0 || nc >= mapa[nf].length
 //                 || mapa[nf][nc] == 'X') {
 //
 //             System.out.println("Moviment erroni");
 //
 //         } else {
 //             fp = nf;
 //             cp = nc;
 //         }
 //     }
 // }
 //
 // if (fp == fd && cp == cd) {
 //     System.out.println("Has guanyat!");
 // } else {
 //     System.out.println("Fi del joc");
 // }
 //
 //
 // =====================================================================
 //             CHULETA DE ADAPTACION RAPIDA
 // =====================================================================
 //
 // OPERADORES:
 //
 // ==    Igual
 // !=    Diferente
 // >     Mayor
 // <     Menor
 // >=    Mayor o igual
 // <=    Menor o igual
 // &&    Y (ambas condiciones)
 // ||    O (alguna condicion)
 // !     Negacion
 // %     Resto de una division
 //
 // =====================================================================
 // CONDICIONES FRECUENTES
 // =====================================================================
 //
 // arr[i] % 2 == 0              -> Par
 // arr[i] % 2 != 0              -> Impar
 // arr[i] % 3 == 0              -> Multiplo de 3
 // arr[i] > 0                   -> Positivo
 // arr[i] < 0                   -> Negativo
 // arr[i] == 0                  -> Cero
 // arr[i] >= 5                  -> Aprobado
 // arr[i] < 5                   -> Suspendido
 // arr[i] > mitjana             -> Superior a la media
 // arr[i] >= 5 && arr[i] <= 10  -> Entre 5 y 10 incluidos
 // arr[i] == valor              -> Coincide con valor
 //
 // Las mismas condiciones sirven en 2D:
 // Cambiar arr[i] por arr[i][j].
 //
 // =====================================================================
 // TIPOS DE DATOS Y LECTURA
 // =====================================================================
 //
 // int numero = sc.nextInt();
 // sc.nextLine();
 //
 // double decimal = sc.nextDouble();
 // sc.nextLine();
 //
 // String text = sc.nextLine();
 //
 // char lletra = sc.next().charAt(0);
 // sc.nextLine();
 //
 // int[] arr = new int[5];
 // double[] arr = new double[5];
 // String[] arr = new String[5];
 // char[] arr = new char[5];
 //
 // int[][] arr = new int[3][4];
 // double[][] arr = new double[3][4];
 // String[][] arr = new String[3][4];
 // char[][] arr = new char[3][4];
 //
 // =====================================================================
 // COMPARAR SEGUN EL TIPO DE DATO
 // =====================================================================
 //
 // int:       arr[i] == numero
 // double:    arr[i] == decimal (valores exactos)
 // char:      arr[i] == 'a'
 // String:    arr[i].equals("Anna")
 // String:    arr[i].equalsIgnoreCase("anna")
 //
 // Si comparas decimales calculados:
 // Math.abs(arr[i] - decimal) < 0.000001
 //
 // =====================================================================
 // VALIDAR DATOS INTRODUCIDOS POR EL USUARIO
 // =====================================================================
 //
 // PEDIR NOTA ENTRE 0 Y 10:
 //
 // double nota;
 // do {
 //     System.out.println("Nota entre 0 i 10:");
 //     nota = sc.nextDouble();
 //     sc.nextLine();
 // } while (nota < 0 || nota > 10);
 //
 // PEDIR POSICION VALIDA DESDE 0:
 //
 // int pos;
 // do {
 //     System.out.println("Posicio:");
 //     pos = sc.nextInt();
 //     sc.nextLine();
 // } while (pos < 0 || pos >= arr.length);
 //
 // PEDIR UN NUMERO ENTERO SIN QUE FALLE CON TEXTO:
 //
 // while (!sc.hasNextInt()) {
 //     System.out.println("Introdueix un nombre enter");
 //     sc.nextLine();
 // }
 // int num = sc.nextInt();
 // sc.nextLine();
 //
 // =====================================================================
 // INTERCAMBIAR DOS ELEMENTOS
 // =====================================================================
 //
 // int aux = arr[i];
 // arr[i] = arr[j];
 // arr[j] = aux;
 //
 // =====================================================================
 // CONTADORES Y ACUMULADORES
 // =====================================================================
 //
 // cont++             -> Aumenta el contador en 1.
 // suma += arr[i]     -> Suma el valor al acumulador.
 // suma += arr[i][j]  -> Lo mismo en matriz.
 //
 // Media 1D:
 // double mitjana = suma / (double) arr.length;
 //
 // Media 2D:
 // double mitjana = suma / (double) cont;
 //
 // Porcentaje:
 // double percentatge = cont * 100.0 / total;
 //
 // =====================================================================
 // PATRONES FUNDAMENTALES DE RECORRIDO
 // =====================================================================
 //
 // ARRAY NORMAL:
 //
 // for (int i = 0; i < arr.length; i++) {
 //     System.out.println(arr[i]);
 // }
 //
 // ARRAY AL REVES:
 //
 // for (int i = arr.length - 1; i >= 0; i--) {
 //     System.out.println(arr[i]);
 // }
 //
 // MATRIZ COMPLETA:
 //
 // for (int i = 0; i < arr.length; i++) {
 //     for (int j = 0; j < arr[i].length; j++) {
 //         System.out.print(arr[i][j] + " ");
 //     }
 //     System.out.println();
 // }
 //
 // MATRIZ POR COLUMNAS:
 //
 // for (int j = 0; j < arr[0].length; j++) {
 //     for (int i = 0; i < arr.length; i++) {
 //         System.out.print(arr[i][j] + " ");
 //     }
 //     System.out.println();
 // }
 //
 // =====================================================================
 // ERRORES QUE DEBES REVISAR ANTES DE ENTREGAR
 // =====================================================================
 //
 // 01. i < arr.length, nunca i <= arr.length.
 // 02. El primer indice es 0.
 // 03. El ultimo indice es length - 1.
 // 04. Array.length sin parentesis.
 // 05. String.length() con parentesis.
 // 06. Matriz: primero fila, despues columna.
 // 07. Strings se comparan con equals().
 // 08. Char utiliza comillas simples.
 // 09. String utiliza comillas dobles.
 // 10. Maximo y minimo empiezan con el primer elemento.
 // 11. Convertir a double al calcular medias de enteros.
 // 12. Limpiar buffer al pasar de nextInt a nextLine.
 // 13. No poner "No existeix" dentro del for.
 // 14. Reiniciar contadores cuando corresponda.
 // 15. Reiniciar sumaFila dentro del for de filas.
 // 16. Validar posiciones antes de acceder al array.
 // 17. No utilizar Arrays.deepToString.
 // 18. Importar Arrays si utilizas Arrays.sort.
 // 19. No utilizar Random.
 // 20. Revisar mensajes exactos del enunciado.
 // 21. No copiar dos declaraciones con el mismo nombre.
 // 22. Probar primera posicion, ultima y valor inexistente.
 //
 // =====================================================================
 //                      FIN DE LA PLANTILLA
 // =====================================================================
 
    }
    
}
