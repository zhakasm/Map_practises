import java.util.HashMap;

public class GetAndContains {
    public static void main(String[] args) {

        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);
        scores.put("Azat", 92);
        scores.put("Dana", 77);

        // get("Aida")
        System.out.println("Aida's score: " + scores.get("Aida"));

        // get("Mira")
        if (scores.containsKey("Mira")) {
            System.out.println("Mira's score: " + scores.get("Mira"));
        } else {
            System.out.println("Mira not found");
        }
    }
}
