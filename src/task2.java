import java.util.*;
public class task2 {
    public static void main(String[] args){
        HashMap<String, Integer> contain = new HashMap<>();
        contain.put("Mira",  null);
        if(contain.containsKey("Mira")){
            System.out.println("Mira found");
        } else if (contain.containsKey("Aida")) {
            System.out.println("Aida not found");
        }
    }
}
