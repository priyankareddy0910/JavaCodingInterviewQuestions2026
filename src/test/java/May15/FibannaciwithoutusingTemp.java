package May15;

public class FibannaciwithoutusingTemp {
    public static void main(String[] args) {
        int n = 10; // Number of terms to print
        int a = 0, b = 1;

        System.out.print("Fibonacci Series: " + a + " " + b + " ");

        for (int i = 2; i < n; i++) {
            b = a + b;
            a = b - a;
            System.out.print(b + " ");
        }
    }
}
