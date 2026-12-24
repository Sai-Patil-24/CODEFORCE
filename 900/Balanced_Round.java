import java.util.*;

public class Balanced_Round {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int k = sc.nextInt();
            int[] a = new int[n];

            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            Arrays.sort(a);

            int maxLen = 1;
            int streak = 1;

            for (int i = 1; i < n; i++) {
                if (a[i] - a[i - 1] <= k) {
                    streak++;
                } else {
                    streak = 1;
                }
                maxLen = Math.max(maxLen, streak);
            }

            System.out.println(n - maxLen);
        }
    }
}