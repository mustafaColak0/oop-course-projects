public class MathHelper {
    
    public static int add(int a, int b) {
        return a + b;
    }

    // "Substrack" yerine doğrusu: subtract
    public static int subtract(int a, int b) {
        return a - b;
    }

    // "multipy" yerine doğrusu: multiply
    public static int multiply(int a, int b) {
        return a * b;
    }
    
    // Küsuratlar kaybolmasın diye return tipini ve parametreleri double yaptık kanka
    public static double divide(double a, double b) {
        if (b == 0) {
            // "zer" yerine doğrusu: zero
            throw new ArithmeticException("Division by zero is not allowed.");
        }
        return a / b;
    }
}