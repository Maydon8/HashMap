import java.util.*;
public class task4 {
    public static void main(String[] args){
       HashMap<String, Integer> map = new HashMap<>();
       map.put("Azat", null);
       System.out.println(map);
       map.remove("Azat");
       map.remove("Aybek");
       System.out.println(map);
    }
}
