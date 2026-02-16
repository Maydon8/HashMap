import java.util.*;
public class task12 {
    public static void main(String[] args) {
    Scanner scan = new Scanner(System.in);
    HashMap<String, Integer> wordCounter = new HashMap<>();
    String text = scan.nextLine();
    String[] text1 = text.split(" ");
    for(String i : text1){
        i = i.toLowerCase();
        wordCounter.putIfAbsent(i, 0);
        }
    for(Map.Entry<String, Integer> entry : wordCounter.entrySet()){
        for(String i : text1){
            i = i.toLowerCase();
            if (entry.getKey().equals(i)){
                wordCounter.replace(i, entry.getValue()+1);
            }
        }
    }
    System.out.println(wordCounter);
    }
}
