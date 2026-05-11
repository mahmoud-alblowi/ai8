import java.util.ArrayList;
import java.util.Scanner;

class User {

    private String username;
    private String password;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public String getUsername() {
        return username;
    }

    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }
}

public class LargeLoginSystem {

    static ArrayList<User> users = new ArrayList<>();
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {

        // Default users
        users.add(new User("admin", "1234"));
        users.add(new User("mahmoud", "pass"));
        users.add(new User("student", "2025"));

        int choice;

        do {
            System.out.println("\n===== LOGIN SYSTEM =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Show Users");
            System.out.println("4. Exit");
            System.out.print("Choose: ");

            choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:
                    register();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    showUsers();
                    break;

                case 4:
                    System.out.println("System Closed.");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 4);
    }

    // Register new user
    public static void register() {

        System.out.print("Enter new username: ");
        String username = input.nextLine();

        // Check if username exists
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                System.out.println("Username already exists!");
                return;
            }
        }

        System.out.print("Enter password: ");
        String password = input.nextLine();

        users.add(new User(username, password));

        System.out.println("Registration Successful!");
    }

    // Login system
    public static void login() {

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter password: ");
        String password = input.nextLine();

        for (User user : users) {

            if (user.getUsername().equals(username)
                    && user.checkPassword(password)) {

                System.out.println("Login Successful!");
                return;
            }
        }

        System.out.println("Invalid username or password!");
    }

    // Show all users
    public static void showUsers() {

        System.out.println("\n=== Registered Users ===");

        for (User user : users) {
            System.out.println("- " + user.getUsername());
        }
    }
}
