import java.util.*;
import java.util.stream.Stream;

public class Main{
    public static void main(String[] args) {
       int[] arr =  new Main().twoSum(new int[]{1,2,5,6,11},13);
       System.out.println(Arrays.toString(arr));
    }

    public int[] twoSum(int[] nums, int target) {
        int diff = 0;
        Map<Integer,Integer> map = new HashMap<>();
        for(int i=0; i<nums.length; i++){
            diff = target - nums[i];
            if(map.containsKey(diff)){
                return new int[]{i,map.get(diff)};
            }else{
                map.put(nums[i], i);
            }
        }
        return null;
    }

}

