/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arraylistapplication;


/**
 *
 * @author alysamiller
 */


import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ArrayListApplication {

    public static void main(String[] args) {
        // Create a Scanner to read user input
        Scanner scanner = new Scanner(System.in);

        // Create an ArrayList to store the names
        ArrayList<String> names = new ArrayList<>();

        // Prompt user to enter 5 names
        System.out.println("Please enter 5 names:");
        for (int i = 0; i < 5; i++) {
            System.out.print("Enter name " + (i + 1) + ": ");
            String name = scanner.nextLine();
            names.add(name);  // Add each name to the ArrayList
        }

        // Display the names "Before Rotating"
        System.out.println("\nBefore Rotating:");
        for (String name : names) {
            System.out.println(name);
        }

        // Rotate the names using Collections.rotate
        Collections.rotate(names, 1); // Rotate by 1 position (shift right)

        // Display the names "After Rotating"
        System.out.println("\nAfter Rotating:");
        for (String name : names) {
            System.out.println(name);
        }

        // Close the scanner
        scanner.close();
    }
}

