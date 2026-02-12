import java.util.HashMap;

public class IsEmptyAndClear {
    public static void main(String[] args) {

        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);

        System.out.println("Is empty before clear: " + scores.isEmpty());

        scores.clear();

        System.out.println("Is empty after clear: " + scores.isEmpty());

        // Re-insert entries
        scores.put("Dana", 80);
        scores.put("Azat", 90);

        System.out.println("Map after re-insert: " + scores);
    }
}
