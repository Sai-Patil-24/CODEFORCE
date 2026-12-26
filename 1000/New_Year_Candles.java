import java.util.Scanner;

public class New_Year_Candles {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int total = a;
        while (a >= b) {
            total += a / b;
            a = a / b + a % b;
        }
        System.out.println(total);
    }
}