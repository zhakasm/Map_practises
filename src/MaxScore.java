import java.util.HashMap;
import java.util.Map;

public class MaxScore {
    public static void main(String[] args) {

        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);
        scores.put("Azat", 92);
        scores.put("Dana", 92);

        int max = Integer.MIN_VALUE;

        for (int score : scores.values()) {
            if (score > max) {
                max = score;
            }
        }

        System.out.println("Max score: " + max);
        System.out.println("Students with max score:");

        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            if (entry.getValue() == max) {
                System.out.println(entry.getKey());
            }
        }
    }
}
