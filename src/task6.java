import java.util.*;
public class task6 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Lisa", 1);
        map.put("Jack", 2);
        map.put("Phil", 3);
        System.out.println(map.getOrDefault("Mira", -1));
        System.out.println(map.getOrDefault("Phil", -1));
    }
}
