import java.util.*;

public class TwoGram {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String s = sc.next();
        
        Map<String, Integer> freqMap = new HashMap<>();
        for (int i = 0; i < n - 1; i++) {
            String twoGram = s.substring(i, i + 2);
            freqMap.put(twoGram, freqMap.getOrDefault(twoGram, 0) + 1);
        }
        
        int maxFreq = 0;
        String result = "";
        
        for (Map.Entry<String, Integer> entry : freqMap.entrySet()) {
            if (entry.getValue() > maxFreq) {
                maxFreq = entry.getValue();
                result = entry.getKey();
            }
        }
        
        System.out.println(result);
        sc.close();
    }
}