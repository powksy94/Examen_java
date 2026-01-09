package Exercice;
import java.util.Scanner;

public class testScanner {

    public static void main(String[] args) {
        try ( Scanner scanner = new Scanner ( System.in)) {

            System.out.println ( "Veuillez saisir votre prénom : ");
            String name = scanner.nextLine();

            System.out.println ( "Veuillez saisir votre nom : ");
            String lastname = scanner.nextLine();

            System.out.println ( "Veuillez saisir votre age: ");
            int age = scanner.nextInt();

            System.out.println("Votre prénom est " + "" + name);

            System.out.println("Votre nom est " + "" + lastname);

            System.out.println("Vous avez " + age + "ans" );
             
             
        }
    }
   
    
}
