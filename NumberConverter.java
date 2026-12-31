import java.util.Scanner;

public class NumberConverter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter decimal number: ");
        int num = sc.nextInt();

        System.out.println("1. Binary");
        System.out.println("2. Octal");
        System.out.println("3. Hexadecimal");

        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        String result = "";
        int base = 0;

        switch (choice) {
            case 1:
                base = 2;
                break;

            case 2:
                base = 8;
                break;

            case 3:
                base = 16;
                break;

            default:
                System.out.println("Invalid Choice");
                return;
        }

        String digits = "0123456789ABCDEF";

        if (num == 0) {
            result = "0";
        }

        while (num > 0) {
            int rem = num % base;
            result = digits.charAt(rem) + result;
            num = num / base;
        }

        System.out.println("Converted Number = " + result);
    }
}