import java.util.*;
public class task15 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        String word = "swiss";
        String[] wordSpl = word.split("");
        for(String i : wordSpl){
            i = i.toLowerCase();
            map.putIfAbsent(i, 0);
        }
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            for(String i : wordSpl){
                i = i.toLowerCase();
                if (entry.getKey().equals(i)){
                    map.replace(i, entry.getValue()+1);
                }
            }
        }
        for(Map.Entry<String, Integer> entry : map.entrySet())
            if (entry.getValue()==1){
                System.out.println(entry);
                break;
            }
    }
}
