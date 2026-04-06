import java.util.ArrayList;
import java.util.Scanner;

class Note {
    String title;
    String content;
    String label;

    Note(String title, String content, String label) {
        this.title = title;
        this.content = content;
        this.label = label;
    }
}

class Subject {
    String name;
    ArrayList<Note> notes = new ArrayList<>();

    Subject(String name) {
        this.name = name;
    }
}

public class ReviewerSystem {

    public static int getValidInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. Please enter a number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    public static String getNonEmptyInput(Scanner sc, String message) {
        String input;
        while (true) {
            System.out.print(message);
            input = sc.nextLine().trim();

            if (!input.isEmpty()) return input;
            else System.out.println("Input cannot be empty. Try again.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Subject> subjects = new ArrayList<>();

        ArrayList<String> studentIDs = new ArrayList<>();
        ArrayList<String> passwords = new ArrayList<>();

        boolean loggedIn = false;

        // LOGIN & REGISTER
        while (true) {
            System.out.println("\n=== Welcome ===");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Choose: ");

            int choice = getValidInt(sc);
            sc.nextLine();

            if (choice == 1) {

                if (studentIDs.isEmpty()) {
                    System.out.println("✗ No account found. Please register first.");
                    continue;
                }

                int attempts = 0;

                while (attempts < 3) {
                    String studentID = getNonEmptyInput(sc, "Student ID: ");
                    String pass = getNonEmptyInput(sc, "Password: ");

                    boolean found = false;

                    for (int i = 0; i < studentIDs.size(); i++) {
                        if (studentIDs.get(i).equals(studentID) &&
                            passwords.get(i).equals(pass)) {
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        System.out.println("✓ Login Successful!");
                        loggedIn = true;
                        break;
                    } else {
                        attempts++;
                        System.out.println("✗ Wrong credentials. Attempts left: " + (3 - attempts));
                    }
                }

                if (loggedIn) break;
                else System.out.println("Too many failed attempts.");

            } else if (choice == 2) {

                while (true) {
                    String newID = getNonEmptyInput(sc, "Register Student ID: ");

                    if (studentIDs.contains(newID)) {
                        System.out.println("✗ Student ID already exists. Try another.");
                        continue;
                    }

                    String newPass = getNonEmptyInput(sc, "Create Password: ");

                    studentIDs.add(newID);
                    passwords.add(newPass);

                    System.out.println("✓ Registration Successful!");
                    break;
                }

            } else if (choice == 3) {
                System.out.println("Exiting...");
                return;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        // MAIN SYSTEM
        while (true) {
            System.out.println("\n=== Main Menu ===");
            System.out.println("1. Add Subject");
            System.out.println("2. View Subjects");
            System.out.println("3. Open Subject");
            System.out.println("4. Edit Subject"); 
            System.out.println("5. Show Stats");
            System.out.println("6. Exit");
            System.out.print("Choose: ");

            int choice = getValidInt(sc);
            sc.nextLine();

            if (choice == 1) {

                String name = getNonEmptyInput(sc, "Enter Subject Name: ");
                subjects.add(new Subject(name));
                System.out.println("✓ Subject added!");

            } else if (choice == 2) {

                if (subjects.isEmpty()) {
                    System.out.println("No subjects found.");
                } else {
                    System.out.println("\n--- Subjects ---");
                    for (int i = 0; i < subjects.size(); i++) {
                        System.out.println((i + 1) + ". " + subjects.get(i).name);
                    }
                }

            } else if (choice == 3) {

                if (subjects.isEmpty()) {
                    System.out.println("No subjects available.");
                    continue;
                }

                System.out.println("\n--- Subjects ---");
                for (int i = 0; i < subjects.size(); i++) {
                    System.out.println((i + 1) + ". " + subjects.get(i).name);
                }

                int index;
                while (true) {
                    System.out.print("Enter subject number: ");
                    index = getValidInt(sc);

                    if (index > 0 && index <= subjects.size()) break;
                    else System.out.println("Invalid subject. Try again.");
                }
                sc.nextLine();

                Subject selected = subjects.get(index - 1);

                while (true) {
                    System.out.println("\n=== " + selected.name + " ===");
                    System.out.println("1. Add Note");
                    System.out.println("2. View Notes");
                    System.out.println("3. Delete Note");
                    System.out.println("4. Back");
                    System.out.print("Choose: ");

                    int subChoice = getValidInt(sc);
                    sc.nextLine();

                    if (subChoice == 1) {

                        String title = getNonEmptyInput(sc, "Title: ");
                        String content = getNonEmptyInput(sc, "Content: ");
                        String label = getNonEmptyInput(sc, "Label: ");

                        selected.notes.add(new Note(title, content, label));
                        System.out.println("✓ Note added!");

                    } else if (subChoice == 2) {

                        if (selected.notes.isEmpty()) {
                            System.out.println("No notes found.");
                        } else {
                            for (int i = 0; i < selected.notes.size(); i++) {
                                Note n = selected.notes.get(i);
                                System.out.println((i + 1) + ". [" + n.label + "] " + n.title);
                                System.out.println("   " + n.content);
                            }
                        }

                    } else if (subChoice == 3) {

                        if (selected.notes.isEmpty()) {
                            System.out.println("No notes to delete.");
                            continue;
                        }

                        int del;
                        while (true) {
                            System.out.print("Enter note number to delete: ");
                            del = getValidInt(sc);

                            if (del > 0 && del <= selected.notes.size()) break;
                            else System.out.println("Invalid number. Try again.");
                        }

                        selected.notes.remove(del - 1);
                        System.out.println("✗ Note deleted!");

                    } else if (subChoice == 4) {
                        break;
                    } else {
                        System.out.println("Invalid choice.");
                    }
                }

            } else if (choice == 4) { //  EDIT SUBJECT

                if (subjects.isEmpty()) {
                    System.out.println("No subjects available.");
                    continue;
                }

                System.out.println("\n--- Subjects ---");
                for (int i = 0; i < subjects.size(); i++) {
                    System.out.println((i + 1) + ". " + subjects.get(i).name);
                }

                int index;
                while (true) {
                    System.out.print("Enter subject number to edit: ");
                    index = getValidInt(sc);

                    if (index > 0 && index <= subjects.size()) break;
                    else System.out.println("Invalid number. Try again.");
                }
                sc.nextLine();

                String newName = getNonEmptyInput(sc, "Enter new subject name: ");
                subjects.get(index - 1).name = newName;

                System.out.println("✓ Subject updated!");

            } else if (choice == 5) {

                System.out.println("Total Subjects: " + subjects.size());

                int totalNotes = 0;
                for (Subject s : subjects) {
                    totalNotes += s.notes.size();
                }

                System.out.println("Total Notes: " + totalNotes);

            } else if (choice == 6) {
                System.out.println("Exiting...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}