import java.util.Scanner;
public class HolidayOfEquality {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        int[] a = new int[n];
        int maxi = 0;
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
            maxi = Math.max(maxi, a[i]);
        }   
        int ans=0;
        for(int i=0;i<n;i++){
            ans+=maxi-a[i];
        }

        System.out.println(ans);

        
        sc.close();
    }
}