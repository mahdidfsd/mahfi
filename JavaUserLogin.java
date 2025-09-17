import java.util.Scanner;

public class JavaUserLogin {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Set Username and Password
        System.out.print("Please set a username: ");
        String username = input.nextLine().trim();

        String password, confirmPassword;
        do
        {
            System.out.print("Please set a password: ");
            password = input.nextLine().trim();
            System.out.print("Please confirm the password: ");
            confirmPassword = input.nextLine().trim();

            if (!password.equals(confirmPassword)) {
                System.out.println("Passwords do not match. Please try again.");
            }
        } while (!password.equals(confirmPassword));

        System.out.println("Your username and password have been set successfully.");

        // Login
        login(input, username, password);

        input.close();
    }

    public static void login(Scanner input, String username, String password) {
        String enteredUsername, enteredPassword;

        for (int attemptsLeft = 3; attemptsLeft > 0; attemptsLeft--) {
            System.out.print("Enter your username: ");
            enteredUsername = input.nextLine().trim();
            System.out.print("Enter your password: ");
            enteredPassword = input.nextLine().trim();

            if (enteredUsername.equals(username) && enteredPassword.equals(password)) {
                System.out.println("Login successful!");
                return;
            } else {
                if (!enteredUsername.equals(username)) {
                    System.out.println("Incorrect username.");
                }
                if (!enteredPassword.equals(password)) {
                    System.out.println("Incorrect password.");
                }
                if (attemptsLeft > 1) {
                    System.out.println("Login failed. Attempts remaining: " + (attemptsLeft - 1));
                } else {
                    System.out.println("Login failed. Your account has been locked.");
                }
            }
        }
    }
}
