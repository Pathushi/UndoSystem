

import java.util.Scanner;

public class UndoSystemDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TextEditor editor = new TextEditor();
        int choice;

        do {
            System.out.println("\n--- Simple Undo Text Editor ---");
            System.out.println("1. Add Text");
            System.out.println("2. Undo");
            System.out.println("3. Show Text");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter text to add: ");
                    String input = sc.nextLine();
                    editor.addText(input);
                    break;
                case 2:
                    editor.undo();
                    break;
                case 3:
                    editor.showText();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 0);

        sc.close();
    }
}
