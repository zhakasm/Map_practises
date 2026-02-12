import java.util.HashMap;

public class GetOrDefaultExample {
    public static void main(String[] args) {

        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);
        scores.put("Dana", 80);

        printScore(scores, "Aida");
        printScore(scores, "Mira");
        printScore(scores, "Azat");
    }

    static void printScore(HashMap<String, Integer> map, String name) {
        int score = map.getOrDefault(name, -1);

        if (score == -1) {
            System.out.println(name + ": Not found");
        } else {
            System.out.println(name + "'s score: " + score);
        }
    }
}
