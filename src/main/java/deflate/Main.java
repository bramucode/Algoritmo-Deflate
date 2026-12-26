package deflate;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Inserisci del testo che verrà compresso con l'algoritmo DEFLATE:");
        String testo = scanner.nextLine();

        // calcolo della memoria
        System.out.println("Il testo inserito occupa " + DeflateUtils.calcoloMemoria(testo) + " bytes nella RAM.");

        scanner.close();
    }
}