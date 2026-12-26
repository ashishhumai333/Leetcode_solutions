/**
 * two_sum
 */
import java.util.*;
public class two_sum {
    public static void main(String[] args) {
        int[] arr={2,7,11,15};                   //Enter your Array
        int target=9;                           //Enter the target
        int[] ans=twoSum(arr,target);
        System.out.println(Arrays.toString(ans));

    }


    //Main method to check the TWO_SUM
    
    public static int[] twoSum(int[] nums, int target) {
        int[] ans=new int[2];
        Map<Integer,Integer> check=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            int temp=target-nums[i];
            if(check.containsKey(temp)){
                ans[0]=i;
                ans[1]=check.get(temp);
                break;
            }
            check.put(nums[i],i);

        }
        return ans;
    }
    
}