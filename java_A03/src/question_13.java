import java.util.Scanner;
public class question_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter hours parked: ");
        int hours = sc.nextInt();
        int charge = 0;

        if (hours <= 2) {
        } else if (hours <= 5) {
            charge = (hours - 2) * 20;
        } else {
            charge = (3 * 20) + (hours - 5) * 50;
        }

        System.out.println("Parking charge: $" + charge);
    }
}
