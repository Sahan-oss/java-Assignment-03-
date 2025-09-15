import java.util.Scanner;
public class question_06 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] prices = new double[5];
        double total = 0;

        for (int i = 0; i < 5; i++) {
            System.out.print("Enter price of item " + (i + 1) + ": ");
            prices[i] = sc.nextDouble();
        }

        for (double price : prices) {
            total += price;
        }

        System.out.println("Total bill: ₹" + total);
    }
}
