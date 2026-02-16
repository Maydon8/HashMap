import java.util.*;

public class task16 {

    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int answer = target - nums[i];
            if (map.containsKey(answer)) {
                System.out.println("Indexes of two numbers: " + map.get(answer) + ", " + i);
            }
            else {
                map.put(nums[i], i);
                System.out.println("No solution found");
            }
        }
    }
}
