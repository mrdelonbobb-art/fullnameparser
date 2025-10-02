import java.util.Scanner;

public class nameparser {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Prompt the user to enter their full name
        System.out.print("Enter your full name (first middle last): ");
        String fullName = scanner.nextLine().trim();

        // Split the trimmed name into parts
        String[] nameParts = fullName.split("\\s+"); // splits on one or more spaces

        String firstName = "";
        String middleName = "";
        String lastName = "";

        if (nameParts.length == 2) {
            // Only first and last name provided
            firstName = nameParts[0];
            lastName = nameParts[1];
        } else if (nameParts.length >= 3) {
            // First, middle, last name provided
            firstName = nameParts[0];
            middleName = nameParts[1];

            // Handle cases with multiple last names (e.g., "Anna Marie Smith Johnson")
            StringBuilder lastNameBuilder = new StringBuilder();
            for (int i = 2; i < nameParts.length; i++) {
                lastNameBuilder.append(nameParts[i]);
                if (i < nameParts.length - 1) {
                    lastNameBuilder.append(" ");
                }
            }
            lastName = lastNameBuilder.toString();
        } else {
            System.out.println("Please enter at least a first and last name.");
            scanner.close();
            return;
        }

        // Display the parsed name parts
        System.out.println("\nParsed Name:");
        System.out.println("First Name: " + firstName);
        System.out.println("Middle Name: " + (middleName.isEmpty() ? "[none]" : middleName));
        System.out.println("Last Name: " + lastName);

        scanner.close();
    }
}

