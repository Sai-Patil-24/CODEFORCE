import java.util.*;

public class SequenceDecreasing {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            Integer[] a = new Integer[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            Arrays.sort(a);

            int ans = 0;
            for (int i = 0; i < n; i++) {
                // a[i] needs at least a[i] elements after it to turn into 0
                if (a[i] <= n - 1 - i) {
                    ans = n - i;
                    break;
                }
            }

            System.out.println(ans);
        }
    }
}