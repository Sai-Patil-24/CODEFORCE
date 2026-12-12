import java.util.*;
public class ToMyCritics {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int t = sc.nextInt();
       while(t-- > 0){
           int a = sc.nextInt();
           int b = sc.nextInt();
           int c = sc.nextInt();

           int maxsum = Math.max(a+b, Math.max(b+c, a+c));
           if(maxsum>=10) 
               System.out.println("YES");
           else
               System.out.println("NO");
       }   
    }
}
