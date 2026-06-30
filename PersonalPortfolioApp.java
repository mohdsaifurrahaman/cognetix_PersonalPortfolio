import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * TASK 1 - Personal Portfolio Console App
 * Cognetix Technology - Java Developer Internship (Foundational Stage)
 *
 * Records and displays personal details, skills, and achievements
 * with basic validation and clear, readable output.
 */ 
public class PersonalPortfolioApp {

    // Holds a single person's record
    static class PortfolioRecord {
        String name;
        String email;
        String phone;
        List<String> skills;
        List<String> achievements;

        PortfolioRecord(String name, String email, String phone,
                         List<String> skills, List<String> achievements) {
            this.name = name;
            this.email = email;
            this.phone = phone;
            this.skills = skills;
            this.achievements = achievements;
        }
    }

    private static final List<PortfolioRecord> records = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=================================================");
        System.out.println("       PERSONAL PORTFOLIO CONSOLE APP");
        System.out.println("=================================================");

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addRecord();
                    break;
                case "2":
                    listRecords();
                    break;
                case "3":
                    running = false;
                    System.out.println("\nThank you for using Personal Portfolio App. Goodbye!");
                    break;
                default:
                    System.out.println("\nInvalid choice. Please select 1, 2, or 3.\n");
            }
        }
        scanner.close();
    }

    // MENU
    private static void printMenu() {
        System.out.println("\n-------------------------------------------------");
        System.out.println("1. Add New Record");
        System.out.println("2. View All Records");
        System.out.println("3. Exit");
        System.out.print("Enter your choice: ");
    }

    //  ADD SAIF DEVELOPER
    private static void addRecord() {
        System.out.println("\n--- Add New Portfolio Record ---");

        String name = promptNonEmpty("Enter Name: ");

        String email;
        while (true) {
            System.out.print("Enter Email: ");
            email = scanner.nextLine().trim();
            if (validateEmail(email)) break;
            System.out.println("Invalid email. Email must contain '@'. Try again.");
        }

        String phone;
        while (true) {
            System.out.print("Enter Phone (digits only): ");
            phone = scanner.nextLine().trim();
            if (validatePhone(phone)) break;
            System.out.println("Invalid phone. Phone must contain digits only. Try again.");
        }

        System.out.print("Enter Skills (comma-separated): ");
        String skillsInput = scanner.nextLine();
        List<String> skills = parseList(skillsInput);

        System.out.print("Enter Achievements (comma-separated): ");
        String achievementsInput = scanner.nextLine();
        List<String> achievements = parseList(achievementsInput);

        PortfolioRecord record = new PortfolioRecord(name, email, phone, skills, achievements);
        records.add(record);

        System.out.println("\nRecord added successfully!");
        displayRecord(record, records.size());
    }

    private static String promptNonEmpty(String message) {
        String input;
        while (true) {
            System.out.print(message);
            input = scanner.nextLine().trim();
            if (!input.isEmpty()) break;
            System.out.println("This field cannot be empty. Try again.");
        }
        return input;
    }

    //  VALIDATE
    private static boolean validateEmail(String email) {
        return email != null && email.contains("@") && !email.trim().isEmpty();
    }

    private static boolean validatePhone(String phone) {
        return phone != null && !phone.isEmpty() && phone.chars().allMatch(Character::isDigit);
    }

    //  PARSE
    private static List<String> parseList(String input) {
        List<String> result = new ArrayList<>();
        if (input == null || input.trim().isEmpty()) return result;

        String[] parts = input.split(",");
        for (String part : parts) {
            String trimmed = part.trim();
            if (!trimmed.isEmpty()) {
                result.add(trimmed);
            }
        }
        return result;
    }

    //  DISPLAY 
    private static void displayRecord(PortfolioRecord record, int index) {
        System.out.println("\n=================================================");
        System.out.println("RECORD #" + index);
        System.out.println("=================================================");

        System.out.println("-- Personal Details --");
        System.out.println("Name : " + record.name);
        System.out.println("Email: " + record.email);
        System.out.println("Phone: " + record.phone);

        System.out.println("\n-- Skills --");
        if (record.skills.isEmpty()) {
            System.out.println("No skills listed.");
        } else {
            for (String skill : record.skills) {
                System.out.println("  - " + skill);
            }
        }

        System.out.println("\n-- Achievements --");
        if (record.achievements.isEmpty()) {
            System.out.println("No achievements listed.");
        } else {
            for (String achievement : record.achievements) {
                System.out.println("  - " + achievement);
            }
        }
        System.out.println("=================================================");
    }

    //  LIST 
    private static void listRecords() {
        if (records.isEmpty()) {
            System.out.println("\nNo records found. Please add a record first.");
            return;
        }

        System.out.println("\n############### ALL PORTFOLIO RECORDS ###############");
        for (int i = 0; i < records.size(); i++) {
            displayRecord(records.get(i), i + 1);
        }
        System.out.println("Total Records: " + records.size());
    }
}