import java.util.*;

public class J01010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            String s = sc.next();
            StringBuilder res = new StringBuilder();
            boolean valid = true;

            for (char c : s.toCharArray()) {
                if (c == '0' || c == '8' || c == '9') {
                    res.append('0');
                } else if (c == '1') {
                    res.append('1');
                } else {
                    valid = false;
                    break;
                }
            }

            String result = res.toString().replaceFirst("^0+", "");
            if (!valid || result.length() == 0) {
                System.out.println("INVALID");
            } else {
                System.out.println(result);
            }
        }
    }
}
