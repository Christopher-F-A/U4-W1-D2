package Esercizio1;

import java.util.Scanner;

public class Esercizio1 {

    public static boolean stringaPariDispari(String s) {
        if (s.length() % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static boolean annoBisestile(int anno) {

        if (anno % 400 == 0) {
            return true;
        } else if (anno % 100 == 0) {
            return false;
        } else if (anno % 4 == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Inserisci una stringa: ");
        String parola = scanner.nextLine();
        System.out.println("Numero di caratteri pari? " + stringaPariDispari(parola));

        System.out.print("Inserisci un anno: ");
        int anno = scanner.nextInt();
        System.out.println("L'anno è bisestile? " + annoBisestile(anno));

        scanner.close();
    }
}