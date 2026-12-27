package basic;
import java.util.Scanner; // 1. Import the Scanner class

public class UserInputExample {
    public static void main(String[] args) {
        
        // 2. Create a Scanner object to read from standard input (keyboard)
        Scanner scanner = new Scanner(System.in);
        
        // 3. Prompt and read Text (String) input
        System.out.print("Enter your name: ");
        String name = scanner.nextLine(); // Reads the whole line of text
        
        // 4. Prompt and read Numerical (Integer) input
        System.out.print("Enter your age: ");
        int age = scanner.nextInt(); // Reads an integer
        
        // 5. Output the data back to the user
        System.out.println("\nHello, " + name + "!");
        System.out.println("You are " + age + " years old.");
        
        // 6. Close the scanner to prevent memory leaks
        scanner.close();
    }
}