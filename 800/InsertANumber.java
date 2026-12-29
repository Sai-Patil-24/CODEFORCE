import java.util.Scanner;

public class InsertANumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder sb = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            long x = sc.nextLong();

            long curMax = 0;
            long sumNormal = 0;
            long sumWithX = x;

            for (int i = 0; i < n; i++) {
                long a = sc.nextLong();
                curMax = Math.max(curMax, a);
                sumNormal += curMax;
                sumWithX += Math.max(curMax, x);

                long ans = Math.max(sumWithX, sumNormal + curMax);
                sb.append(ans).append(i == n - 1 ? "\n" : " ");
            }
        }

        System.out.print(sb);
        sc.close();
    }
}