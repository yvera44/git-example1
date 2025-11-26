package com.pluralsight;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("How old are you? ");
        int age = scanner.nextInt();

        if (age < 18) {
            System.out.println("You are a minor!");
        }
        else {
            System.out.println("You are an adult!");
        }
    }
}
