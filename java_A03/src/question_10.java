public class question_10 {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java Question10 num1 operator num2");
            return;
        }

        double num1 = Double.parseDouble(args[0]);
        String op = args[1];
        double num2 = Double.parseDouble(args[2]);
        double result = 0;

        switch (op) {
            case "+": result = num1 + num2; break;
            case "-": result = num1 - num2; break;
            case "*": result = num1 * num2; break;
            case "/":
                if (num2 != 0) result = num1 / num2;
                else {
                    System.out.println("Division by zero not allowed.");
                    return;
                }
                break;
            default: System.out.println("Invalid operator");
        }

        System.out.println("Result: " + result);
    }
}
