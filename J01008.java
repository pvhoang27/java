import java.util.*;

public class J01008 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int test = 1; test <= t; test++) {
            long n = sc.nextLong();
            System.out.print("Test " + test + ": ");

            for (long i = 2; i * i <= n; i++) {
                int count = 0;
                while (n % i == 0) {
                    count++;
                    n /= i;
                }
                if (count > 0) System.out.print(i + "(" + count + ") ");
            }

            if (n > 1) System.out.print(n + "(1)");
            System.out.println();
        }
    }
}
