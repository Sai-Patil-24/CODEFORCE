import java.util.Scanner;

public class BrainsPhotos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();

        for (int i = 0; i < n * m; i++) {
            char pixel = sc.next().charAt(0);
            if (pixel == 'C' || pixel == 'M' || pixel == 'Y') {
                System.out.println("#Color");
                sc.close();
                return;
            }
        }

        System.out.println("#Black&White");
        sc.close();
    }
}