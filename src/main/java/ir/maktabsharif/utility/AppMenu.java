package ir.maktabsharif.utility;

import java.util.Scanner;

public class AppMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final UserMenu userMenu;

    public AppMenu(UserMenu userMenu) {
        this.userMenu = userMenu;
    }

    public void menu() {
        while (true) {
            printInitialMenu();
            int choice = scanner.nextInt();
            switch (choice) {
                case 1:
                    userMenu.login();
                    break;
                case 2:
                    userMenu.register();
                    break;
                    case 3:
                        System.out.println("Exiting");
                        scanner.close();
                        return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private void printInitialMenu() {
        System.out.println("Exam management system");
        System.out.println("1.Login");
        System.out.println("2.Register");
        System.out.println("3.Exit");
    }
}
