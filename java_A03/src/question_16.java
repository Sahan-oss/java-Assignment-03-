import java.util.Scanner;
public class question_16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] cakes = new int[5];
        int count = 0;

        for (int i = 0; i < cakes.length; i++) {
            System.out.print("Enter price of cake " + (i + 1) + ": ");
            cakes[i] = sc.nextInt();
            if (cakes[i] > 500) count++;
        }

        System.out.println("Cakes costing more than $500: " + count);
    }
}
