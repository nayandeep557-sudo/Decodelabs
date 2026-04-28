import java.util.*;

public class TextRecognizer {
    
    static Map<String, String[]> patterns = new HashMap<>();
    
    static void init() {
        // Simple digit patterns (5x3 grid flattened)
        patterns.put("0", new String[]{
            "01110", "10001", "10001", "10001", "01110"
        });
        patterns.put("1", new String[]{
            "00100", "01100", "00100", "00100", "01110"
        });
        patterns.put("2", new String[]{
            "01110", "10001", "00100", "01000", "11111"
        });
        patterns.put("3", new String[]{
            "01110", "10001", "00110", "10001", "01110"
        });
        patterns.put("4", new String[]{
            "10001", "10001", "11111", "00001", "00001"
        });
        patterns.put("5", new String[]{
            "11111", "01000", "01110", "00001", "01110"
        });
        patterns.put("A", new String[]{
            "01110", "10001", "11111", "10001", "10001"
        });
        patterns.put("B", new String[]{
            "11110", "10001", "11110", "10001", "11110"
        });
        patterns.put("C", new String[]{
            "01110", "10001", "10000", "10001", "01110"
        });
    }
    
    static double match(String[] input, String[] pattern) {
        double matches = 0;
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[i].length(); j++) {
                if (input[i].charAt(j) == pattern[i].charAt(j)) 
                    matches++;
            }
        }
        return matches / (input.length * input[0].length());
    }
    
    static String recognize(String[] input) {
        String best = "?";
        double bestScore = 0;
        for (String key : patterns.keySet()) {
            double score = match(input, patterns.get(key));
            if (score > bestScore) {
                bestScore = score;
                best = key;
            }
        }
        return bestScore > 0.7 ? best : "?";
    }
    
    public static void main(String[] args) {
        init();
        
        System.out.println("=== Text Recognition ===\n");
        
        // Test samples
        String[][][] tests = {
            { // "1"
                new String[]{"00100", "01100", "00100", "00100", "01110"}
            },
            { // "5"
                new String[]{"11111", "01000", "01110", "00001", "01110"}
            },
            { // "A" (slightly noisy)
                new String[]{"01100", "10001", "11111", "10001", "10001"}
            },
            { // "0"
                new String[]{"01110", "10001", "10001", "10001", "01110"}
            }
        };
        
        for (int i = 0; i < tests.length; i++) {
            String result = recognize(tests[i][0]);
            System.out.println("Test " + (i+1) + ": " + result);
        }
        
        // Custom input
        String[] custom = {"01110", "10001", "10001", "10001", "01110"};
        System.out.println("\nCustom '0': " + recognize(custom));
    }
}