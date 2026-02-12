import java.util.HashMap;

public class RemoveByKey {
    public static void main(String[] args) {

        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);
        scores.put("Azat", 92);
        scores.put("Dana", 77);

        Integer removed = scores.remove("Azat");
        if (removed != null) {
            System.out.println("Azat removed successfully");
        }

        Integer removed2 = scores.remove("NonExisting");
        if (removed2 == null) {
            System.out.println("NonExisting not found");
        }

        System.out.println(scores);
    }
}
