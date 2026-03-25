package org.example;

public class uc6_HelloApp {
    public static void main(String[] args) {

        // If no arguments
        if (args.length == 0) {
            System.out.println("Hello, World!");
            return;
        }

        String result = "Hello ";

        // Add all names with comma
        for (String name : args) {
            result += name + ", ";
        }

        // Remove trailing comma and space
        result = result.substring(0, result.length() - 2);

        // Add exclamation
        result += "!";

        System.out.println(result);
    }
}
