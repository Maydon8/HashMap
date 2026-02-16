import java.util.*;
public class task8 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Aida", 85);
        System.out.println(map);
        map.replace("Aida", 85, 86);
        System.out.println(map);
        map.replace("Aida", 91);
        System.out.println(map);
    }
}