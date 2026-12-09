import java.util.Scanner;

public class Composite_Permutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            if (n <= 3) {
                System.out.println(-1);
                continue;
            }

            int[] p = new int[n + 1];
            p[1] = 4;
            p[4] = 1;

            int even = 2;
            int odd = 3;

            if (n % 2 == 1) {
                p[3] = 3;
                odd = 5;
            }

            for (int i = 2; i <= n; i++) {
                if (i == 4 || (n % 2 == 1 && i == 3)) continue;
                if (i % 2 == 1) {
                    p[i] = even;
                    even += 2;
                    if (even == 4) even += 2;
                } else {
                    p[i] = odd;
                    odd += 2;
                }
            }

            StringBuilder sb = new StringBuilder();
            for (int i = 1; i <= n; i++) {
                sb.append(p[i]).append(" ");
            }
            System.out.println(sb.toString().trim());
        }
        sc.close();
    }
}