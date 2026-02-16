import java.util.*;
public class task11 {
    public static void main(String[] args) {
        HashMap<String, Integer> map = new HashMap<>();
        int i = 0;
        for(Map.Entry<String, Integer> entry : map.entrySet()){
            if(!map.isEmpty() && entry.getValue()>i){
                i = entry.getValue();
            }else System.out.println("Hash map is empty");
        }
        System.out.println(i);
    }
}
