import java.util.*;
public class task13 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        HashMap<String, Integer> charCounter = new HashMap<>();
        String text = scan.nextLine();
        String[] text1 = text.split("");
        for(String i : text1){
            i = i.toLowerCase();
            charCounter.putIfAbsent(i, 0);
        }
        for(Map.Entry<String, Integer> entry : charCounter.entrySet()){
            for(String i : text1){
                i = i.toLowerCase();
                if (entry.getKey().equals(i)){
                    charCounter.replace(i, entry.getValue()+1);
                }
            }
        }
        System.out.println(charCounter);
    }
}
