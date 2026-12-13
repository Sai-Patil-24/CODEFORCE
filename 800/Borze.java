import java.util.Scanner;

public class Borze {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (scanner.hasNext()) {
            String s = scanner.next();
            StringBuilder result = new StringBuilder();
            
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) == '.') {
                    result.append('0');
                } else if (s.charAt(i) == '-') {
                    if (s.charAt(i + 1) == '.') {
                        result.append('1');
                    } else {
                        result.append('2');
                    }
                    i++; // Skip the second character of the two-character Borze code
                }
            }
            
            System.out.println(result.toString());
        }
        scanner.close();
    }
}