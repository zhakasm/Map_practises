import java.util.ArrayList;
import java.util.HashMap;
import java.util.Arrays;

public class GroupByLength {
    public static void main(String[] args) {

        String[] words = {"hi","book","java","sun","loop","map"};
        HashMap<Integer, ArrayList<String>> map = new HashMap<>();

        for (String word : words) {
            map.computeIfAbsent(word.length(), k -> new ArrayList<>()).add(word);
        }

        System.out.println(map);
    }
}

