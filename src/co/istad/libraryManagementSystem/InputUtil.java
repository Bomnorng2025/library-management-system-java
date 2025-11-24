package co.istad.libraryManagementSystem;

import java.util.Scanner;

public class InputUtil {
    public static Scanner scanner = new Scanner(System.in);

    public static String getText(String label) {
        System.out.print(label);
        return scanner.nextLine();
    }

    public static Integer getInteger(String label) {
        do {
            try {
                System.out.print(label);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println(e.getMessage());
            }
        } while (true);
    }
}
