package Hashing;

import java.util.HashMap;

public class SubarraySumEqualsK {
    public static int solve(int[] nums,int k) {
        int n = nums.length;
        int cnt = 0;
        for(int i = 0; i <n; i++){
            int sum = 0;
            for(int j = i; j <n; j++) {
                sum += nums[j];
                if(sum == k) {
                    cnt++;
                }
            }
        }
        return cnt;
    }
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
        int[] nums = {1,1,1}; // nums arrayu
        int k = 2; // k
        int ans = solve(nums,k);
        System.out.println("Total no. of sub arrays whose sum is equal to K is : " + ans);
    }
}
