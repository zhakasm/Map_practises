import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class InvertMap {
    public static void main(String[] args) {

        HashMap<String, Integer> studentScore = new HashMap<>();
        studentScore.put("Aida", 90);
        studentScore.put("Azat", 85);
        studentScore.put("Dana", 90);
        studentScore.put("Mira", 85);

        HashMap<Integer, ArrayList<String>> scoreStudents = new HashMap<>();

        for (Map.Entry<String, Integer> entry : studentScore.entrySet()) {
            int score = entry.getValue();
            String name = entry.getKey();

            scoreStudents
                    .computeIfAbsent(score, k -> new ArrayList<>())
                    .add(name);
        }

        System.out.println(scoreStudents);
    }
}
