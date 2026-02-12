import java.util.HashMap;

public class DetectDuplicates {
    public static void main(String[] args) {

        String[] items = {"apple","banana","apple","orange","banana","kiwi"};
        HashMap<String, Integer> freq = new HashMap<>();

        for (String item : items) {
            freq.put(item, freq.getOrDefault(item, 0) + 1);
        }

        System.out.println("Unique items:");
        for (String key : freq.keySet()) {
            if (freq.get(key) == 1) {
                System.out.println(key);
            }
        }

        System.out.println("Duplicates:");
        for (String key : freq.keySet()) {
            if (freq.get(key) > 1) {
                System.out.println(key + " = " + freq.get(key));
            }
        }
    }
}
