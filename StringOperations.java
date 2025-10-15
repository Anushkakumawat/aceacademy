package Assignment1;
import java.util.*;

/**
 * @filename - StringOperations.java
 * @description - Entry point of my code
 * @author - Anushka Kumawat
 */



public class StringOperations {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter string: ");
        String inputText = scanner.nextLine();

        StringManipulator manipulator = new StringManipulator(inputText);

        while (true) {
            System.out.println("\n--- STRING OPERATIONS MENU ---");
            System.out.println("1. Append String");
            System.out.println("2. Count Words");
            System.out.println("3. Replace Substring");
            System.out.println("4. Check Palindrome");
            System.out.println("5. Splice");
            System.out.println("6. Split String");
            System.out.println("7. Find Max Repeated Character");
            System.out.println("8. Sort String");
            System.out.println("9. Right Shift");
            System.out.println("10. Reverse String");
            System.out.println("11. Exit");
            System.out.print("Enter choice: ");
            if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Please enter an integer.");
                    scanner.nextLine(); 
                    break;
            }
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter string to append: ");
                    String appendText = scanner.nextLine();
                    System.out.println("After append: " + manipulator.append(appendText));
                    break;
                case 2:
                    System.out.println("Word count: " + manipulator.countWords());
                    break;
                case 3:
                    System.out.print("Enter substring to replace: ");
                    String oldSubstring = scanner.nextLine();
                    System.out.print("Enter replacement: ");
                    String newSubstring = scanner.nextLine();
                    System.out.println("After replace: " + manipulator.replace(oldSubstring, newSubstring));
                    break;
                case 4:
                    System.out.println(manipulator.isPalindrome() ? "Palindrome" : "Not palindrome");
                    break;
                case 5:
                    System.out.print("Enter start index: ");
                    if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Please enter an integer.");
                    scanner.nextLine(); 
                    break;
                    }
                    int startIndex = scanner.nextInt();
                    System.out.print("Enter length to remove: ");
                    if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Please enter an integer.");
                    scanner.nextLine(); 
                    break;
                    }
                    int lengthToRemove = scanner.nextInt();

                    System.out.println("After splice: " + manipulator.splice(startIndex, lengthToRemove));
                    break;
                case 6:
                    System.out.print("Enter delimiter: ");
                    String delimiter = scanner.nextLine();
                    String[] segments = manipulator.split(delimiter);
                    System.out.println("Split parts:");
                    for (String part : segments)
                        System.out.print(part + " ");
                    System.out.println();
                    break;
                case 7:
                    manipulator.maxRepeat();
                    break;
                case 8:
                    System.out.println("Sorted characters: ");
                    manipulator.sort();
                    break;
                case 9:
                    System.out.print("Enter shift amount: ");
                   if (!scanner.hasNextInt()) {
                    System.out.println("Invalid input! Please enter an integer.");
                    scanner.nextLine(); 
                    break;
                    }
                    int shiftAmount = scanner.nextInt();
                    System.out.println("After shift: " + manipulator.shift(shiftAmount));
                    break;
                case 10:
                    System.out.println("Reversed string: " + manipulator.reverse());
                    break;
                case 11:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
