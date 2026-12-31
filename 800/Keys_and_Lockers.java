
import java.util.Scanner;

public class Keys_and_Lockers {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] lockers = new int[n];
            int mina = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                lockers[i] = sc.nextInt();
                if (lockers[i] %3!=2) {
                    mina = Math.min(mina, lockers[i]);
                }
            }
            if(mina == Integer.MAX_VALUE) {
                System.out.println(-1);
            } else {
                System.out.println(mina);
            }
        }

       
    }
}
