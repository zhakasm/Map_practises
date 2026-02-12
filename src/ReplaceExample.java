import java.util.HashMap;

public class ReplaceExample {
    public static void main(String[] args) {

        HashMap<String, Integer> scores = new HashMap<>();
        scores.put("Aida", 85);

        boolean replaced = scores.replace("Aida", 85, 86);
        System.out.println("Conditional replace success: " + replaced);

        scores.replace("Aida", 91); // без условия
        scores.replace("Mira", 80); // ключа нет — ничего не произойдёт

        System.out.println(scores);
    }
}
