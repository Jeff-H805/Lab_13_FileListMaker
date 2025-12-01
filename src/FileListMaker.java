import java.io.*;
import java.nio.file.*;
import java.util.*;

public class FileListMaker {

    private static ArrayList<String> list = new ArrayList<>();
    private static boolean needsToBeSaved = false;
    private static String currentFilename = null;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            String choice = sc.nextLine().toUpperCase();

            try {
                switch (choice) {
                    case "A": addItem(sc); break;
                    case "D": deleteItem(sc); break;
                    case "I": insertItem(sc); break;
                    case "M": moveItem(sc); break;
                    case "C": clearList(); break;
                    case "O": openFile(sc); break;
                    case "S": saveFile(sc); break;
                    case "V": viewList(); break;
                    case "Q": running = quitProgram(sc); break;
                    default: System.out.println("Invalid option.");
                }
            } catch (IOException e) {
                System.out.println("File error: " + e.getMessage());
            } catch (NumberFormatException e) {
                System.out.println("Invalid number input.");
            }
        }
    }

    // --- Menu Printing ---
    private static void printMenu() {
        System.out.println("\nMenu: A=Add, D=Delete, I=Insert, M=Move, C=Clear, O=Open, S=Save, V=View, Q=Quit");
    }

    // --- Core Operations ---
    private static void addItem(Scanner sc) {
        System.out.print("Enter item: ");
        list.add(sc.nextLine());
        needsToBeSaved = true;
    }

    private static void deleteItem(Scanner sc) {
        viewList();
        System.out.print("Enter index to delete: ");
        int idx = Integer.parseInt(sc.nextLine());
        if (idx >= 0 && idx < list.size()) {
            list.remove(idx);
            needsToBeSaved = true;
        } else {
            System.out.println("Invalid index.");
        }
    }

    private static void insertItem(Scanner sc) {
        viewList();
        System.out.print("Enter index to insert at: ");
        int idx = Integer.parseInt(sc.nextLine());
        System.out.print("Enter item: ");
        String item = sc.nextLine();
        if (idx >= 0 && idx <= list.size()) {
            list.add(idx, item);
            needsToBeSaved = true;
        } else {
            System.out.println("Invalid index.");
        }
    }

    private static void moveItem(Scanner sc) {
        viewList();
        System.out.print("Enter index of item to move: ");
        int from = Integer.parseInt(sc.nextLine());
        System.out.print("Enter new index: ");
        int to = Integer.parseInt(sc.nextLine());
        if (from >= 0 && from < list.size() && to >= 0 && to <= list.size()) {
            String item = list.remove(from);
            list.add(to, item);
            needsToBeSaved = true;
        } else {
            System.out.println("Invalid index.");
        }
    }

    private static void clearList() {
        list.clear();
        needsToBeSaved = true;
    }

    private static void viewList() {
        System.out.println("Current List:");
        for (int i = 0; i < list.size(); i++) {
            System.out.println(i + ": " + list.get(i));
        }
    }

    // --- File Handling ---
    private static void openFile(Scanner sc) throws IOException {
        if (needsToBeSaved) {
            System.out.print("Unsaved changes. Save first? (Y/N): ");
            if (sc.nextLine().equalsIgnoreCase("Y")) saveFile(sc);
        }
        System.out.print("Enter filename to open: ");
        String input = sc.nextLine();
        if (!input.endsWith(".txt")) {
            input += ".txt";
        }
        currentFilename = input;
        list.clear();
        list.addAll(Files.readAllLines(Paths.get(currentFilename)));
        needsToBeSaved = false;
        System.out.println("Loaded list from " + currentFilename);
    }

    private static void saveFile(Scanner sc) throws IOException {
        if (currentFilename == null) {
            System.out.print("Enter filename to save: ");
            String input = sc.nextLine();
            if (!input.endsWith(".txt")) {
                input += ".txt";
            }
            currentFilename = input;
        }
        Files.write(Paths.get(currentFilename), list);
        needsToBeSaved = false;
        System.out.println("List saved to " + currentFilename);
    }

    private static boolean quitProgram(Scanner sc) throws IOException {
        if (needsToBeSaved) {
            System.out.print("Unsaved changes. Save before quitting? (Y/N): ");
            if (sc.nextLine().equalsIgnoreCase("Y")) saveFile(sc);
        }
        return false;
    }
}
