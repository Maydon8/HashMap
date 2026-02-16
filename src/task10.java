import java.util.*;
public class task10 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        map.put("Michael", 85);
        map.put("Lisa", 90);
        map.put("Asema", 80);
        map.put("Jack", 75);
        int count = 0;
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            if(entry.getValue()>=80){
                count++;
            }
        }
        System.out.println(count);
    }
}
