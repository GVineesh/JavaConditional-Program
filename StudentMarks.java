import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int sum = 0;
        int count = 0;

        for (int i = 1; i <= 10; i++) {

            System.out.print("Enter mark of student " + i + ": ");
            int mark = sc.nextInt();

            if (mark == -1) {
                break;
            }

            if (mark < 0 || mark > 100) {
                System.out.println("Invalid Mark");
                continue;
            }

            sum = sum + mark;
            count++;
        }

        if (count > 0) {
            double average = (double) sum / count;
            System.out.println("Average Marks = " + average);
        } else {
            System.out.println("No valid marks entered");
        }
    }
}