package org.example;

public class uc7_HelloApp {
    public static void main(String[] args) {

        // If no arguments
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        // Join names with comma
        String joinedNames = String.join(", ", args);

        // Print greeting
        System.out.println("Hello " + joinedNames + "!");
    }
}
