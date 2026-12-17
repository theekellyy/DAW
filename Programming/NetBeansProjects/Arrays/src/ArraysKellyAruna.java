import java.io.PrintStream;
import java.util.Random;
import java.util.Scanner;

public class ArraysKellyAruna {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }

    static Scanner sc = new Scanner(System.in);
    static Random rnd = new Random();

    public static void main(String[] args) {
        int option;

        do {
            System.out.println();
            System.out.println("===== MAIN MENU =====");
            System.out.println("1. DNI / NIE letter");
            System.out.println("2. Sort student names");
            System.out.println("3. Store inventory");
            System.out.println("4. Casino roulette");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            String text = sc.nextLine().trim();

            if (text.matches("\\d")) {
                option = Integer.parseInt(text);
            } else {
                option = -1;
            }

            switch (option) {
                case 1:
                    exercise1();
                    break;
                case 2:
                    exercise2();
                    break;
                case 3:
                    exercise3();
                    break;
                case 4:
                    exercise4();
                    break;
                case 0:
                    System.out.println("Bye!");
                    break;
                default:
                    System.err.println("Invalid option, try again.");
            }
        } while (option != 0);
    }

    static void exercise1() {
        char[] letters = {'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B',
            'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E'};

        String type;
        do {
            System.out.print("DNI or NIE? ");
            type = sc.nextLine().trim().toUpperCase();
            if (!type.equals("DNI") && !type.equals("NIE")) {
                System.out.println("Please, write DNI or NIE.");
            }
        } while (!type.equals("DNI") && !type.equals("NIE"));

        if (type.equals("DNI")) {
            String dni;
            do {
                System.out.print("Enter your DNI (without the letter): ");
                dni = sc.nextLine().trim();
                if (!dni.matches("\\d{8}")) {
                    System.out.println("The DNI must have exactly 8 digits.");
                }
            } while (!dni.matches("\\d{8}"));

            int number = Integer.parseInt(dni);
            int position = number % 23;
            System.out.println("Your full DNI is " + dni + letters[position]);
        } else {
            String nie;
            do {
                System.out.print("Enter your NIE (without the final letter): ");
                nie = sc.nextLine().trim().toUpperCase();
                if (!nie.matches("[XYZ]\\d{7}")) {
                    System.out.println("The NIE must be X, Y or Z followed by 7 digits.");
                }
            } while (!nie.matches("[XYZ]\\d{7}"));

            char first = nie.charAt(0);
            String firstDigit;
            if (first == 'X') {
                firstDigit = "0";
            } else if (first == 'Y') {
                firstDigit = "1";
            } else {
                firstDigit = "2";
            }

            int number = Integer.parseInt(firstDigit + nie.substring(1));
            int position = number % 23;
            System.out.println("Your full NIE is " + nie + letters[position]);
        }
    }

    static void exercise2() {
        String[] names = new String[5];

        for (int i = 0; i < names.length; i++) {
            System.out.print("Enter the name of student " + (i + 1) + ": ");
            names[i] = sc.nextLine().trim();
        }

        String order;
        do {
            System.out.print("Ascending or descending order? (A/D): ");
            order = sc.nextLine().trim().toUpperCase();
            if (!order.equals("A") && !order.equals("D")) {
                System.err.println("Please, write A or D.");
            }
        } while (!order.equals("A") && !order.equals("D"));

        String[] sorted = new String[names.length];
        for (int i = 0; i < names.length; i++) {
            sorted[i] = names[i];
        }

        for (int i = 0; i < sorted.length - 1; i++) {
            for (int j = 0; j < sorted.length - 1 - i; j++) {
                boolean change;
                if (order.equals("A")) {
                    change = sorted[j].compareToIgnoreCase(sorted[j + 1]) > 0;
                } else {
                    change = sorted[j].compareToIgnoreCase(sorted[j + 1]) < 0;
                }

                if (change) {
                    String aux = sorted[j];
                    sorted[j] = sorted[j + 1];
                    sorted[j + 1] = aux;
                }
            }
        }

        System.out.println("Before sorting: " + listToText(names));
        System.out.println("After sorting:  " + listToText(sorted));
    }

    static String listToText(String[] array) {
        String text = "";
        for (int i = 0; i < array.length; i++) {
            text += array[i];
            if (i < array.length - 1) {
                text += ", ";
            }
        }
        return text;
    }


    static void exercise3() {
        String[] products = {"Teclat", "Ratolí", "Monitor", "Auriculars", "Webcam",
            "Micròfon", "Disc SSD", "Memòria RAM"};
        double[] prices = {45.50, 22.00, 189.99, 59.95, 39.00, 75.00, 64.50, 49.90};
        int[] units = new int[8];

        for (int i = 0; i < units.length; i++) {
            units[i] = rnd.nextInt(16);
        }

        System.out.println("INVENTORY");
        double total = 0;
        for (int i = 0; i < products.length; i++) {
            System.out.println(products[i] + ": " + prices[i] + " € (" + units[i] + " u.)");
            total += prices[i] * units[i];
        }

        total = Math.round(total * 100) / 100.0;
        System.out.println("Total value of the warehouse: " + total + " €");

        System.out.println();
        System.out.println("STOCK ALERTS (less than 5 units)");
        boolean alerts = false;
        for (int i = 0; i < products.length; i++) {
            if (units[i] == 0) {
                System.out.println("- " + products[i] + ": OUT OF STOCK");
                alerts = true;
            } else if (units[i] < 5) {
                System.out.println("- " + products[i] + ": low stock (" + units[i] + " u.)");
                alerts = true;
            }
        }
        if (!alerts) {
            System.out.println("No alerts, all the products have enough stock.");
        }
    }

    static void exercise4() {
        String[] colors = new String[37];
        for (int i = 0; i < colors.length; i++) {
            if (i == 0) {
                colors[i] = "green";
            } else {
                boolean even = i % 2 == 0;
                if (i <= 10 || (i >= 19 && i <= 28)) {
                    if (even) {
                        colors[i] = "black";
                    } else {
                        colors[i] = "red";
                    }
                } else {
                    if (even) {
                        colors[i] = "red";
                    } else {
                        colors[i] = "black";
                    }
                }
            }
        }

        System.out.println("CASINO ROULETTE");
        System.out.println("1. Parity (even / odd)");
        System.out.println("2. Color (red / black / green)");
        System.out.println("3. Number (0-36)");

        String typeText;
        do {
            System.out.print("Choose the type of bet: ");
            typeText = sc.nextLine().trim();
            if (!typeText.matches("[123]")) {
                System.err.println("Invalid option, choose 1, 2 or 3.");
            }
        } while (!typeText.matches("[123]"));
        int type = Integer.parseInt(typeText);

        String bet = "";
        int betNumber = -1;

        if (type == 1) {
            do {
                System.out.print("Even or odd? ");
                bet = sc.nextLine().trim().toLowerCase();
                if (!bet.equals("even") && !bet.equals("odd")) {
                    System.out.println("Please, write even or odd.");
                }
            } while (!bet.equals("even") && !bet.equals("odd"));
        } else if (type == 2) {
            do {
                System.out.print("Red, black or green? ");
                bet = sc.nextLine().trim().toLowerCase();
                if (!bet.equals("red") && !bet.equals("black") && !bet.equals("green")) {
                    System.err.println("Please, write red, black or green.");
                }
            } while (!bet.equals("red") && !bet.equals("black") && !bet.equals("green"));
        } else {
            boolean valid = false;
            do {
                System.out.print("Which number do you bet on (0-36)? ");
                String text = sc.nextLine().trim();
                if (text.matches("\\d{1,2}")) {
                    betNumber = Integer.parseInt(text);
                    if (betNumber >= 0 && betNumber <= 36) {
                        valid = true;
                    }
                }
                if (!valid) {
                    System.err.println("It must be a number between 0 and 36.");
                }
            } while (!valid);
        }

        int result = rnd.nextInt(37);
        System.out.println("The ball has stopped at " + result + " (" + colors[result] + ")");

        boolean win = false;
        if (type == 1) {
            if (result != 0) {
                if (result % 2 == 0 && bet.equals("even")) {
                    win = true;
                } else if (result % 2 == 1 && bet.equals("odd")) {
                    win = true;
                }
            }
        } else if (type == 2) {
            win = colors[result].equals(bet);
        } else {
            win = result == betNumber;
        }

        if (win) {
            System.out.println("Congratulations, you won!");
        } else {
            System.out.println("Sorry, you lost. Better luck next time.");
        }
    }
}


    
    
