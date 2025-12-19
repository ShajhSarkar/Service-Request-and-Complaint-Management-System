// File: src/com/service/Main.java
package com.service;

import com.service.view.UserView;
import com.service.view.AdminView;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        UserView userView = new UserView();
        AdminView adminView = new AdminView();
        
        while (true) {
            System.out.println("\n===== WASHING MACHINE SERVICE SYSTEM =====");
            System.out.println("1. USER Login");
            System.out.println("2. ADMIN Login");
            System.out.println("3. Exit");
            System.out.print("Select option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline
            
            switch (choice) {
                case 1:
                    userView.showLoginMenu();
                    break;
                case 2:
                    adminView.showLoginMenu();
                    break;
                case 3:
                    System.out.println("Thank you for using the system!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid option!");
            }
        }
    }
}