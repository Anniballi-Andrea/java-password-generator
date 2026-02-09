package org.lessons.java.security;

import java.util.Scanner;

public class PasswordGenerator {
    public static void main(String[] args) {
        String firstName;
        String secondName;
        String color;
        int dayOfBirth;
        int monthOfBirth;
        int yearOfBirt;

        Scanner in = new Scanner(System.in);

        firstName = in.nextLine();
        secondName = in.nextLine();
        color = in.nextLine();
        dayOfBirth = in.nextInt();
        monthOfBirth = in.nextInt();
        yearOfBirt = in.nextInt();

        int number = dayOfBirth + monthOfBirth + yearOfBirt;

        System.out.println(
                firstName + "-" + secondName + "-" + color + "-" + number);

    }
}
