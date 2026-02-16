import java.util.*;
public class task22 {
    public static void main(String[] args) {
        String[] words = {"apple","banana","apple","orange","banana","apple"};
        Map<String, Integer> freq = new HashMap<>();
        for (String word : words) {
            freq.put(word, freq.getOrDefault(word, 0) + 1);
        }
        List<Map.Entry<String, Integer>> list = new ArrayList<>(freq.entrySet());
        list.sort((a, b) -> b.getValue() - a.getValue());
        System.out.println("Top 2 frequent words:");
        for (int i = 0; i < Math.min(2, list.size()); i++) {
            System.out.println(list.get(i).getKey() + "->" + list.get(i).getValue());
        }
    }
}
