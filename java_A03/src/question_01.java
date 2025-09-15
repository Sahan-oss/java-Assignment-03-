import java.util.Scanner;
public class question_01 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter car speed: ");
        int speed = sc.nextInt();

        if (speed > 80) {
            System.out.println("Speeding");
        } else if (speed >= 40) {
            System.out.println("Normal");
        } else {
            System.out.println("Slow");
        }
    }
}
