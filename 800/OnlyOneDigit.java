import java.util.*;
public class OnlyOneDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int x = sc.nextInt();
            int small = Integer.MAX_VALUE;
            while (x > 0) {
                int digit = x % 10;
                small = Math.min(small, digit);
                x /= 10;
            }
            System.out.println(small);
           
        }
    }
}