import java.util.*;

public class TopKWords {
    public static void main(String[] args) {

        String text = "java is fun and java is powerful and fun";
        String[] words = text.split(" ");

        HashMap<String, Integer> freq = new HashMap<>();
        for (String w : words) {
            freq.put(w, freq.getOrDefault(w, 0) + 1);
        }

        ArrayList<Map.Entry<String, Integer>> list =
                new ArrayList<>(freq.entrySet());

        list.sort((a, b) -> b.getValue() - a.getValue());

        System.out.println("Top 2 frequent words:");
        for (int i = 0; i < Math.min(2, list.size()); i++) {
            System.out.println(list.get(i).getKey() +
                    " = " + list.get(i).getValue());
        }
    }
}
