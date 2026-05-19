import java.io.*;
import java.util.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class myDigitalDiary {
    static String newPin = "1234";
    private static String currentPin = newPin; // Initial PIN
    private static final String FILE_NAME = "my_notes1.txt";

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("=== ADVANCED SECURE DIGITAL DIARY ===");
        System.out.print("Enter Security PIN to Access: ");
        String enteredPin = br.readLine();

        if (enteredPin.equals(currentPin)) {
            System.out.println("\nAccess Granted!");
            showMenu(br);
        } else {
            System.out.println("Incorrect PIN! Access Denied.");
        }
    }

    public static void showMenu(BufferedReader reader) throws IOException {
        while (true) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Write a New Note");
            System.out.println("2. Read All Notes");
            System.out.println("3. Search Notes");
            System.out.println("4. Delete a Note");          
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            
            try {
                int choice = Integer.parseInt(reader.readLine());
                if (choice == 1) writeNote(reader);
                else if (choice == 2) readNotes();
                else if (choice == 3) searchNote(reader);
                else if (choice == 4) deleteNote(reader);
                else if (choice == 5) {
                    System.out.println("Closing Diary. Stay Safe!");
                    break;
                } else System.out.println("Invalid choice!");
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid number!");
            }
        }
    }

    // Method 1: Write with Timestamp and ID
    public static void writeNote(BufferedReader reader) throws IOException {
        int nextId = 1;
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            while (br.readLine() != null) nextId++;
        } catch (IOException e) { }

        // Logic for Date and Time
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss");
        String now = dtf.format(LocalDateTime.now());

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            System.out.print("Enter your note: ");
            String note = reader.readLine();
            // Storing: ID. [Date Time] Content
            bw.write(nextId + ". [" + now + "] " + note); 
            bw.newLine();
            System.out.println("Note #" + nextId + " saved successfully!");
        }
    }

    // Method 2: Read All
    public static void readNotes() {
        System.out.println("\n--- YOUR SAVED NOTES ---");
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) System.out.println(line);
            Runtime.getRuntime().exec("notepad.exe " + FILE_NAME);
        } catch (IOException e) {
            System.out.println("Diary is empty or file not found.");
        }
    }

    // Method 3: Search Functionality
    public static void searchNote(BufferedReader reader) throws IOException {
        System.out.print("Enter keyword to search: ");
        String keyword = reader.readLine().toLowerCase();
        boolean found = false;

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            System.out.println("\n--- Search Results ---");
            while ((line = br.readLine()) != null) {
                if (line.toLowerCase().contains(keyword)) {
                    System.out.println(line);
                    found = true;
                }
            }
            if (!found) System.out.println("No notes match that keyword.");
        } catch (IOException e) {
            System.out.println("Error reading file.");
        }
    }

    // Method 4: Delete with Rewrite Logic
    public static void deleteNote(BufferedReader reader) throws IOException {
        List<String> allNotes = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = br.readLine()) != null) allNotes.add(line);
        } catch (IOException e) { return; }

        System.out.print("Enter Entry ID to delete: ");
        String idToDelete = reader.readLine() + ".";
        boolean removed = allNotes.removeIf(n -> n.startsWith(idToDelete));

        if (removed) {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, false))) {
                for (String n : allNotes) {
                    bw.write(n);
                    bw.newLine();
                }
            }
            System.out.println("Note deleted!");
        } else System.out.println("ID not found!");
    }

        }
