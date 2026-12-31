import java.util.Scanner;

public class Sticky_Key {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();
            int count = 0;
            int i = 0;
            while (i < n + 1) {
                int j = i;
                while (j < n + 1 && s.charAt(j) == s.charAt(i)) {
                    j++;
                }
                if (j - i >= 2) {
                    count++;
                }
                i = j;
            }
            System.out.println(count);
        }
    }
}