import java.util.*;

/**
 * Notes Taking Application
 * A simple console-based app to add, view, search and delete notes.
 * Author: Manish Chouhan
 */
public class NotesApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> notes = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n--- NOTES APP ---");
            System.out.println("1. Add Note");
            System.out.println("2. View All Notes");
            System.out.println("3. Search Note");
            System.out.println("4. Delete Note");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {              // input validation
                System.out.println("Invalid input! Please enter a number (1-5).");
                sc.next();
                choice = 0;
                continue;
            }
            choice = sc.nextInt();
            sc.nextLine();                       // consume leftover newline

            switch (choice) {
                case 1:
                    System.out.print("Enter note: ");
                    String note = sc.nextLine().trim();
                    if (note.isEmpty()) {
                        System.out.println("Empty note cannot be saved.");
                    } else {
                        notes.add(note);
                        System.out.println("Note added successfully!");
                    }
                    break;

                case 2:
                    if (notes.isEmpty()) {
                        System.out.println("No notes available.");
                    } else {
                        System.out.println("\nYour Notes:");
                        for (int i = 0; i < notes.size(); i++) {
                            System.out.println((i + 1) + ". " + notes.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter keyword to search: ");
                    String keyword = sc.nextLine().trim().toLowerCase();
                    boolean found = false;
                    for (int i = 0; i < notes.size(); i++) {
                        if (notes.get(i).toLowerCase().contains(keyword)) {
                            System.out.println((i + 1) + ". " + notes.get(i));
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("No matching note found.");
                    }
                    break;

                case 4:
                    if (notes.isEmpty()) {
                        System.out.println("No notes to delete.");
                        break;
                    }
                    System.out.print("Enter note number to delete: ");
                    if (!sc.hasNextInt()) {
                        System.out.println("Invalid number!");
                        sc.next();
                        break;
                    }
                    int index = sc.nextInt();
                    sc.nextLine();
                    if (index >= 1 && index <= notes.size()) {
                        notes.remove(index - 1);
                        System.out.println("Note deleted successfully!");
                    } else {
                        System.out.println("Invalid note number!");
                    }
                    break;

                case 5:
                    System.out.println("Thank you for using Notes App. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please select 1-5.");
            }
        } while (choice != 5);

        sc.close();
    }
}
