import java.util.HashMap;

public class WordFrequency {
    public static void main(String[] args) {

        String text = "Java is fun and Java is powerful and fun";
        String[] words = text.toLowerCase().split(" ");

        HashMap<String, Integer> freq = new HashMap<>();

        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }

        System.out.println(freq);
    }
}
