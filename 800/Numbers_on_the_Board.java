import java.util.Scanner;

public class Numbers_on_the_Board {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int l = sc.nextInt();
            int r = sc.nextInt();
            
            int maxKeep = 1;
            
            if (l <= 0 && r >= 0) {
                int k = Math.min(-l, r);
                maxKeep = 2 * k + 1;
                if (l < -k || r > k) {
                    maxKeep++;
                }
            }
            
            System.out.println((r - l + 1) - maxKeep);
        }
    }
}