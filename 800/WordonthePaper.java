import java.util.Scanner;

public class WordonthePaper {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            String word = "";

            for (int i = 0; i < 8; i++) {
                String row = sc.next();
                for (int j = 0; j < 8; j++) {
                    char ch = row.charAt(j);
                    if (ch != '.') {
                        word += ch;
                    }
                }
            }

            System.out.println(word);
        }
    }
}