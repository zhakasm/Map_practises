import java.util.HashMap;

public class UpdateValue {
    public static void main(String[] args) {

        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);
        scores.put("Azat", 92);
        scores.put("Dana", 77);

        Integer oldValue = scores.put("Dana", 80);

        System.out.println("Old value for Dana: " + oldValue);
        System.out.println("Updated map: " + scores);
    }
}
