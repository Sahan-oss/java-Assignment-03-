import java.util.Scanner;
public class question_17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4};

        int first = arr[0];
        for (int i = 0; i < arr.length - 1; i++) {
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = first;

        System.out.print("After rotation: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
