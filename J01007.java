import java.util.*;
public class J01007 {
  public static boolean isFibonacci(long n) {
    if (n < 0) return false;
    long a = 0, b = 1;
    while (b < n) {
      long temp = b;
      b += a;
      a = temp;
    }
    return b == n || a == n;
  }
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while (t-- > 0) {
      long n = sc.nextLong();
      if (isFibonacci(n)) {
        System.out.println("YES");
      } else {
        System.out.println("NO");
        
      }
    }
  }
}
