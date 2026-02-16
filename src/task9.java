import java.util.*;
public class task9 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aizat", 80);
        map.put("Adil", 95);
        System.out.println(map.keySet());
        System.out.println(map.values());
        for(Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry);
        }
    }
}