import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class RemoveConditionally {
    public static void main(String[] args) {

        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);
        scores.put("Azat", 55);
        scores.put("Dana", 40);
        scores.put("Mira", 75);

        Iterator<Map.Entry<String, Integer>> it = scores.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<String, Integer> entry = it.next();
            if (entry.getValue() < 60) {
                it.remove(); // безопасно
            }
        }

        System.out.println(scores);
    }
}
