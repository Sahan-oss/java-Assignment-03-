import java.util.Scanner;
public class question_09 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] temps = new int[7];

        for (int i = 0; i < 7; i++) {
            System.out.print("Enter temperature for day " + (i + 1) + ": ");
            temps[i] = sc.nextInt();
        }

        int max = temps[0], min = temps[0];
        for (int t : temps) {
            if (t > max) max = t;
            if (t < min) min = t;
        }

        System.out.println("Highest: " + max + "°C, Lowest: " + min + "°C");
    }
}
