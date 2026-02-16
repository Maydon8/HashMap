import java.util.*;
public class task21 {
    public static void main(String[] args) {
        Map<String, Integer> studentScores = new HashMap<>();
        studentScores.put("Aida", 90);
        studentScores.put("Azat", 85);
        studentScores.put("Dana", 90);
        Map<Integer, List<String>> inverted = new HashMap<>();
        for (Map.Entry<String, Integer> entry : studentScores.entrySet()) {
            inverted.computeIfAbsent(entry.getValue(), k -> new ArrayList<>()).add(entry.getKey());
        }
        System.out.println(inverted);
    }
}

