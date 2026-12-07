package Hashing;

import java.util.HashMap;

public class SubarraySumEqualsK {
    public static int countSubarray(int[] nums,int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int count = 0;
        int sum = 0;
        for(int num : nums) {
            sum += num;
            if(map.containsKey(sum-k)){
                count+=map.get(sum-k);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return count;
    }
    public static void main(String[] args) {
        int[] nums = {1,1,1};
        int k = 2;
        int ans = countSubarray(nums,k);
        System.out.println("Total no. of sub arrays whose sum is equal to K is : " + ans);
    }
}
