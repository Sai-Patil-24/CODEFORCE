import java.util.*;

public class Move_Brackets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            
            int balance = 0;
            int moves = 0;
            
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) == '(') {
                    balance++;
                } else {
                    balance--;
                }
                
                // Unmatched ')' found; move it to the end
                if (balance < 0) {
                    moves++;
                    balance = 0;
                }
            }
            
            System.out.println(moves);
        }
    }
}