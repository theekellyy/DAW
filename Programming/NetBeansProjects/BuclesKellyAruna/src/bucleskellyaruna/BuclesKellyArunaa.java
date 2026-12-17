package bucleskellyaruna;

import java.io.PrintStream;
import java.util.Scanner;


public class BuclesKellyArunaa {

    static {
        System.setOut(new PrintStream(System.out, true, java.nio.charset.StandardCharsets.UTF_8));
        System.setErr(new PrintStream(System.err, true, java.nio.charset.StandardCharsets.UTF_8));
    }
    public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    
    // 1
        int option=0;
        do { System.out.println("""
                   
=== PRINCIPAL MENU===
1. Saving plan
2. Price calculation
3. Letter counter
4. Year of birth calculator                                                                                
5. Multiplication tables                          
6. Exit

Choose an option (number only):
                                
                                                      """);
option=s.nextInt();
s.nextLine();
switch(option){
    case 1:
        System.out.print("Introduce the initial value: ");
    double initial = s.nextDouble();
        s.nextLine();
    double capital = initial;
    for (int month = 1; month <= 12; month++) {
    double interest = capital * 0.015;
    capital += interest;
        System.out.println("Month " + month + ": " + Math.round(capital * 100) / 100.0 + " €");
    }
    double benefit = capital - initial;
        System.out.println("Total benefit: " + Math.round(benefit * 100) / 100.0 + " €");        break;
        
    case 2:
    double price = 14.95;
    int total, students, retired;
    boolean valid;

    do {
        System.out.print("Total tickets: ");
        total = s.nextInt();
        System.out.print("Student tickets: ");
        students = s.nextInt();
        System.out.print("Retired tickets: ");
        retired = s.nextInt();
        s.nextLine();

        valid = total > 0 && students >= 0 && retired >= 0 && students + retired <= total;
        if (!valid) {
        System.out.println("Error: invalid data. Please enter everything again.");
        }
    } while (!valid);

    int normal = total - students - retired;
    double normalPrice = normal * price;
    double studentPrice = students * price * 0.80;
    double retiredPrice = retired * price * 0.50;
    double totalPrice = normalPrice + studentPrice + retiredPrice;

    System.out.println("--- PURCHASE SUMMARY ---");
    System.out.println("Normal tickets: " + normal + " = " + Math.round(normalPrice * 100) / 100.0 + " €");
    System.out.println("Student tickets (-20%): " + students + " = " + Math.round(studentPrice * 100) / 100.0 + " €");
    System.out.println("Retired tickets (-50%): " + retired + " = " + Math.round(retiredPrice * 100) / 100.0 + " €");
    System.out.println("TOTAL: " + Math.round(totalPrice * 100) / 100.0 + " €");
        break;

    case 3:
        String text = """
            Cybersecurity is one of the most critical areas in modern network management.
            During 2025, Ransomware attacks increased by 37% worldwide, affecting more
            than 1200 companies and public institutions. To prevent intrusions,
            administrators apply SSL/TLS 1.3 protocols, end-to-end encryption (AES-256),
            and multi-factor authentication systems (MFA). Remember: 90% of security
            incidents start with a deceptive Phishing email!
            """;
    int vowels = 0;
    int consonants = 0;
    int digits = 0;
    int symbols = 0;

    for (int i = 0; i < text.length(); i++) {
    char c = text.charAt(i);

    if (!Character.isWhitespace(c)) {
    if (Character.isLetter(c)) {
    char lower = Character.toLowerCase(c);
    if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
    vowels++;
                } else {
                    consonants++;
                }
            } else if (Character.isDigit(c)) {
                digits++;
            } else {
                symbols++;
            }
        }
    }

    System.out.println("Vowels: " + vowels);
    System.out.println("Consonants: " + consonants);
    System.out.println("Digits: " + digits);
    System.out.println("Symbols: " + symbols);
        break;

    case 4:
    System.out.print("Enter your age: ");
    int age = s.nextInt();
    s.nextLine();
    int currentYear = java.time.Year.now().getValue();
    int birthYear = currentYear - age;

    for (int year = birthYear; year < currentYear; year++) {
        int ageInYear = year - birthYear;
        if (ageInYear == 0) {
            System.out.println("In " + year + " you were born");
        } else if (ageInYear == 1) {
            System.out.println("In " + year + " you were 1 year old");
        } else {
            System.out.println("In " + year + " you were " + ageInYear + " years old");
        }
    }
    System.out.println("Current age: you are " + age + " years old");
        break;

    case 5:
    System.out.print("Introduce a number: ");
    int numero = s.nextInt();
        s.nextLine();
    for (int fila = 1; fila <= numero; fila++) {
    for (int columna = 1; columna <= 4; columna++) {
         System.out.print(fila * columna + "\t");
        }
        System.out.println();
    }
        break;
        
    case 6:
    System.out.println("Thank you! Till next time.");
        break;
        
    default:
    System.out.println("Invalid number, please try again.");
 }
        } while (option!=6);
        
    }
    
}
