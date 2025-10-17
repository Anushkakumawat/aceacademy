

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter string input: ");
        String userString = sc.nextLine();

        System.out.print("Enter number input: ");
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input! Please enter an integer.");
            sc.nextLine();
        }
        int userNumber = sc.nextInt();

        StringNumberProcessor stringProcessor = new StringNumberProcessor(userString);
        StringNumberProcessor numberProcessor = new StringNumberProcessor(userNumber);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Number to Words");
            System.out.println("2. Prime Number Checker");
            System.out.println("3. Binary to Decimal");
            System.out.println("4. Fibonacci");
            System.out.println("5. Count Consonants");
            System.out.println("6. Snake to Camel");
            System.out.println("7. Frequency Encoding");
            System.out.println("8. Character Expansion");
            System.out.println("9. Count Unique Palindromes");
            System.out.println("10. Longest Unique Substring");
            System.out.println("11. Exit");
            System.out.print("Enter your choice: ");

            if (!sc.hasNextInt()) {
                System.out.println("Invalid input! Please enter an integer.");
                sc.nextLine();
                break;
            }
            int choice = sc.nextInt();

            System.out.println("\n--- OUTPUT ---");
            switch (choice) {
                case 1:
                    System.out.println(numberProcessor.numberToWords());
                    break;
                case 2:
                    System.out.println(numberProcessor.isPrimeNumber() ? "Prime Number" : "Not Prime Number");
                    break;
                case 3:
                    int decimal = stringProcessor.convertBinaryToDecimal();
                    System.out.println(decimal == -1 ? "invalid input" : "Decimal equivalent: " + decimal);
                    break;
                case 4:
                    System.out.println(numberProcessor.fibonacci());
                    break;
                case 5:
                    System.out.println(stringProcessor.countConsonants());
                    break;
                case 6:
                    System.out.println(stringProcessor.convertSnakeToCamel());
                    break;
                case 7:
                    System.out.println(stringProcessor.encodeCharacterFrequency());
                    break;
                case 8:
                    System.out.println(stringProcessor.expandCharacters());
                    break;
                case 9:
                    System.out.println(stringProcessor.countUniquePalindromes());
                    break;
                case 10:
                    System.out.println(stringProcessor.longestUniqueSubstring());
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
