import java.util.*;
public class task14 {
    public static void main(String[] args) {
        String[] words = {"hi","book","java","sun","loop","map"};
        HashMap<Integer, ArrayList<String>> map = new HashMap<>();
        for(String i : words){
        map.computeIfAbsent(i.length(), k -> new ArrayList<>()).add(i);
        }
        System.out.println(map);
    }
}