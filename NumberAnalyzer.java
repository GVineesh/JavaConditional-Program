import java.util.Scanner;

public class NumberAnalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("1. Positive or Negative");
        System.out.println("2. Even or Odd");
        System.out.println("3. Divisible by 5");
        System.out.println("4. Palindrome");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                if (num > 0)
                    System.out.println("Positive Number");
                else if (num < 0)
                    System.out.println("Negative Number");
                else
                    System.out.println("Zero");
                break;

            case 2:
                if (num % 2 == 0)
                    System.out.println("Even Number");
                else
                    System.out.println("Odd Number");
                break;

            case 3:
                if (num % 5 == 0)
                    System.out.println("Divisible by 5");
                else
                    System.out.println("Not Divisible by 5");
                break;

            case 4:
                int original = num;
                int reverse = 0;

                while (num > 0) {
                    int rem = num % 10;
                    reverse = reverse * 10 + rem;
                    num = num / 10;
                }

                if (original == reverse)
                    System.out.println("Palindrome Number");
                else
                    System.out.println("Not a Palindrome");
                break;

            default:
                System.out.println("Invalid Choice");
        }
    }
}