import java.util.Scanner;

public class VladandtheBestofFive {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        
        while (t-- > 0) {
            String s = sc.next();
            int countA = 0;
            
            for (int i = 0; i < 5; i++) {
                if (s.charAt(i) == 'A') {
                    countA++;
                }
            }
            
            System.out.println(countA >= 3 ? "A" : "B");
        }
        
        sc.close();
    }
}