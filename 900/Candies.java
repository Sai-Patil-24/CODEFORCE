import java.util.Scanner;

public class Candies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int divisor = 3; // starts at 2^2 - 1

            while (n % divisor != 0) {
                divisor = divisor * 2 + 1; // 3, 7, 15, 31, ...
            }

            System.out.println(n / divisor);
        }
    }
}