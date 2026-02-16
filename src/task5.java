import java.util.*;
public class task5 {
    public static void main(String[] args){
        HashMap<String, Integer> map =  new HashMap<>();
        map.put("a", 1);
        map.put("b", 2);
        map.put("c", 3);
        System.out.println(map+" "+ map.isEmpty());
        map.clear();
        System.out.println(map+" "+ map.isEmpty());
    }
}
