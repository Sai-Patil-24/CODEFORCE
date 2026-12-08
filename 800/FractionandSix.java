import java.util.Scanner;

public class FractionandSix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int m = sc.nextInt();

            String p = sc.next();
            String q = sc.next();

            int[] freqP = new int[26];
            int[] freqQ = new int[26];

            for (int i = 0; i < n; i++) {
                freqP[p.charAt(i) - 'a']++;
            }
            for (int j = 0; j < m; j++) {
                freqQ[q.charAt(j) - 'a']++;
            }

            boolean ok = true;
            for (int c = 0; c < 26; c++) {
                char ch = (char) ('a' + c);
                if (ch == 's' || ch == 'i' || ch == 'x') {
                    if (freqP[c] != freqQ[c] + 1) {
                        ok = false;
                        break;
                    }
                } else {
                    if (freqP[c] != freqQ[c]) {
                        ok = false;
                        break;
                    }
                }
            }

            System.out.println(ok ? "YES" : "NO");
        }
        sc.close();
    }
}