/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.arahabaki.actividad_4;

import java.util.Scanner;

/**
 *
 * @author Lisaa
 */
public class Actividad_4 {

    public static void main(String[] args) {
        AddressBook book = new AddressBook();
        book.load();
        Scanner scanner = new Scanner(System.in);
        int option;

        do {
            System.out.println("\n=== Telephonic Agenda ===");
            System.out.println("1. List");
            System.out.println("2. Create");
            System.out.println("3. Delete");
            System.out.println("4. Save and Exit");
            System.out.print("Choose an option: ");
            
            if (scanner.hasNextInt()) {
                option = scanner.nextInt();
                scanner.nextLine(); // Limpia el buffer

                switch (option) {
                    case 1:
                        book.list();
                        break;
                    case 2:
                        System.out.print("Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Number: ");
                        String number = scanner.nextLine();
                        book.create(number, name);
                        break;
                    case 3:
                        System.out.print("Number to delete: ");
                        String numberToDelete = scanner.nextLine();
                        book.delete(numberToDelete);
                        break;
                    case 4:
                        book.save();
                        System.out.println("Agenda saved\n");
                        break;
                    default:
                        System.out.println("Please select a valid option.\n");
                }
            } else {
                System.out.println("Invalid input. Please enter a number.\n");
                scanner.nextLine();
                option = 0;
            }

        } while (option != 4);
    }
}