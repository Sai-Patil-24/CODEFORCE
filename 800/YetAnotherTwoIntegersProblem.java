import java.util.Scanner;

public class YetAnotherTwoIntegersProblem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            
            int diff = Math.abs(a - b);
            int moves = (int) Math.ceil(diff / 10.0);
            
            System.out.println(moves);
        }
        
        sc.close();
    }
}