
import java.util.Scanner;

public class CheapTravel {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();  // target
        int m = sc.nextInt();
        int a = sc.nextInt();
        int b = sc.nextInt();

        int cost = 0;
        while (n > 0) {
            if (n >= m) {
                cost += Math.min(b, m * a);
                n -= m;
            } else {
                cost += Math.min(n * a, b);
                n = 0;
            }
        }
        System.out.println(cost);
        
    }
}
