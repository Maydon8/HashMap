import java.util.*;
public class task17 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        String[] fruits = {"apple","banana","apple","orange","banana","kiwi"};
        for(String i : fruits){
            i = i.toLowerCase();
            map.putIfAbsent(i, 0);
        }
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            for(String i : fruits){
                i = i.toLowerCase();
                if (entry.getKey().equals(i)){
                    map.replace(i, entry.getValue()+1);
                }
            }
        }
        for(Map.Entry<String, Integer> entry : map.entrySet()){
        if (entry.getValue()>1){
            System.out.println("Dublicates: " + entry);
        }
    }
}
}
