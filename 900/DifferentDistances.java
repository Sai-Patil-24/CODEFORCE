import java.util.*;

public class DifferentDistances {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();

            // 1. Print: 1 2 ... n
            for (int i = 1; i <= n; i++) {
                out.append(i).append(' ');
            }

            // 2. Print: 1 1 2 2 ... n n
            for (int i = 1; i <= n; i++) {
                out.append(i).append(' ').append(i).append(' ');
            }

            // 3. Print: 1 2 ... n (swap m and m+1 if n is odd)
            int m = (n + 1) / 2;
            for (int i = 1; i <= n; i++) {
                int val = i;
                if (n % 2 == 1) {
                    if (i == m) val = m + 1;
                    else if (i == m + 1) val = m;
                }
                out.append(val).append(i == n ? '\n' : ' ');
            }
        }

        System.out.print(out);
        sc.close();
    }
}


// easy approach
import java.util.*;

public class DifferentDistances {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {

            int n = sc.nextInt();

            // First row: 1 2 3 ... n
            for (int i = 1; i <= n; i++) {
                System.out.print(i + " ");
            }

            // Second row: 1 1 2 2 ... n n
            for (int i = 1; i <= n; i++) {
                System.out.print(i + " " + i + " ");
            }

            // Third row
            for (int i = 1; i <= n; i++) {

                if (n % 2 == 1 && i == (n + 1) / 2) {
                    System.out.print((i + 1) + " ");
                }
                else if (n % 2 == 1 && i == (n + 3) / 2) {
                    System.out.print((i - 1) + " ");
                }
                else {
                    System.out.print(i + " ");
                }
            }

            System.out.println();
        }

        sc.close();
    }
}