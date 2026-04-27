package zehraalataşmainclass;

import java.util.Scanner;

public class ZehraAlataşMainClass {

    public static void main(String[] args) {
        MultiLinkedList deneme = new MultiLinkedList();
        gui gui = new gui();
        Scanner input = new Scanner(System.in);

        System.out.print("manuel or simulation (1 or 2): ");
        int choice = input.nextInt();

        if (choice == 1) {
            while (!deneme.isGameOver()) {
                System.out.print("column: ");
                int column = input.nextInt();

                System.out.print("value: ");
                int value = input.nextInt();
                if (column > 0 && column < 6) {
                    deneme.addNumber(value, column);
                } else {
                    System.out.println("Invalid column number! Try again.");
                }
            }
            System.exit(0);

        } else if (choice == 2) {
            while (!deneme.isGameOver()) {
                gui.setVisible(true);
            }

        } else {
            System.out.print("Invalid value.");
        }
    }
}
