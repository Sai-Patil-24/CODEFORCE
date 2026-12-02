import java.util.Scanner;

public class PredominantFrequencyDivision {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
            }

            int i = 0;
            int sum = 0;
            boolean foundLeft = false;

            while (i <= n - 3) {
                sum += (a[i] == 1) ? 1 : -1;
                if (sum >= 0) {
                    foundLeft = true;
                    break;
                }
                i++;
            }

            if (!foundLeft) {
                System.out.println("NO");
                continue;
            }

            sum = 0;
            boolean foundMid = false;
            for (int j = i + 1; j <= n - 2; j++) {
                sum += (a[j] <= 2) ? 1 : -1;
                if (sum >= 0) {
                    foundMid = true;
                    break;
                }
            }

            System.out.println(foundMid ? "YES" : "NO");
        }
    }
}