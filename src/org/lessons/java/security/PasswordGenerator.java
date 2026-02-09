package org.lessons.java.security;

import java.util.Scanner;

public class PasswordGenerator {
    public static void main(String[] args) {
        String firstName;
        String lastName;
        String color;
        int dayOfBirth;
        int monthOfBirth;
        int yearOfBirt;

        Scanner input = new Scanner(System.in);

        System.out.println("inserisci il tuo nome");
        firstName = input.nextLine();
        System.out.println("inserisci il tuo cognome");
        lastName = input.nextLine();
        System.out.println("inserisci il tuo colore preferito");
        color = input.nextLine();

        System.out.println("inserisci il giorno di nascita");
        dayOfBirth = input.nextInt();
        System.out.println("inserisci il mese di nascita in numero");
        monthOfBirth = input.nextInt();
        System.out.println("inserisci l'anno di nascita");
        yearOfBirt = input.nextInt();

        int number = dayOfBirth + monthOfBirth + yearOfBirt;

        System.out.println(
                "La password generata è: " + firstName + "-" + lastName + "-" + color + "-" + number);

    }
}
