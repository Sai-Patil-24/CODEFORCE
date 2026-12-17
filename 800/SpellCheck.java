import java.util.*;

public class SpellCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        String target = "Timru";

        while (t-- > 0) {
            int n = sc.nextInt();
            String s = sc.next();

            if (n != 5) {
                System.out.println("NO");
                continue;
            }

            char[] chars = s.toCharArray();
            Arrays.sort(chars);
            System.out.println(new String(chars).equals(target) ? "YES" : "NO");
        }
    }
}