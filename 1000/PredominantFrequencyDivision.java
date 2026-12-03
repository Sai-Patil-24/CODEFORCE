import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int[] prefMid = new int[n + 1];
            for (int i = 0; i < n; i++) {
                prefMid[i + 1] = prefMid[i] + (a[i] <= 2 ? 1 : -1);
            }

            int[] maxRight = new int[n + 1];
            maxRight[n - 1] = prefMid[n - 1];
            for (int i = n - 2; i >= 1; i--) {
                maxRight[i] = Math.max(prefMid[i], maxRight[i + 1]);
            }

            int leftSum = 0;
            boolean ok = false;
            for (int i = 0; i <= n - 3; i++) {
                leftSum += (a[i] == 1 ? 1 : -1);
                if (leftSum >= 0 && maxRight[i + 2] >= prefMid[i + 1]) {
                    ok = true;
                    break;
                }
            }

            System.out.println(ok ? "YES" : "NO");
        }
    }
}