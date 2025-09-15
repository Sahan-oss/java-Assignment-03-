import java.util.Scanner;
public class question_03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;

        for (int i = 1; i <= 3; i++) {
            System.out.print("Enter mark " + i + ": ");
            total += sc.nextInt();
        }

        double avg = total / 3.0;
        System.out.println("Average: " + avg);
        if (avg >= 40) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }
}
