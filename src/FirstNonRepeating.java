import java.util.HashMap;

public class FirstNonRepeating {
    public static void main(String[] args) {

        String text = "swiss";
        HashMap<Character, Integer> freq = new HashMap<>();

        for (char c : text.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        Character result = null;
        for (char c : text.toCharArray()) {
            if (freq.get(c) == 1) {
                result = c;
                break;
            }
        }

        System.out.println(result == null ? "None" : result);
    }
}
