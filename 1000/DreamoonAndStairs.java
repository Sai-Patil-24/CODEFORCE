import java.util.Scanner;

public class DreamoonAndStairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        int minMoves = (n + 1) / 2;
        int ans = ((minMoves + m - 1) / m) * m;

        if (ans <= n) {
            System.out.println(ans);
        } else {
            System.out.println(-1);
        }
    }
}