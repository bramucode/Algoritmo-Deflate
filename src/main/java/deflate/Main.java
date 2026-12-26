package deflate;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci del testo che verrà compresso con l'algoritmo DEFLATE:");
        String testo = scanner.nextLine();



        scanner.close();
    }
}