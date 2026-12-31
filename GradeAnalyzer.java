import java.util.Scanner;

public class GradeAnalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your grade (A, B, C, D, F): ");
        char grade = sc.next().toUpperCase().charAt(0);

        switch (grade) {

            case 'A':
                System.out.println("Performance: Excellent");
                System.out.println("Remarks: Outstanding Work");
                break;

            case 'B':
                System.out.println("Performance: Very Good");
                System.out.println("Remarks: Keep it up");
                break;

            case 'C':
                System.out.println("Performance: Good");
                System.out.println("Remarks: Can improve");
                break;

            case 'D':
            case 'F':
                System.out.println("Performance: Poor");
                System.out.println("Remarks: Need more practice");
                break;

            default:
                System.out.println("Invalid Grade");
        }
    }
}