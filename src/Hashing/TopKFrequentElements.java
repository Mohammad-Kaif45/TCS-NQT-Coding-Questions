package Hashing;

import java.util.Arrays;
import java.util.HashMap;
import java.util.PriorityQueue;

public class TopKFrequentElements {
    public static int[] topKFrequent(int[] nums,int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        // array to map insertion
        for(int num : nums) { //
            map.put(num,map.getOrDefault(num,0) + 1);
        }

        PriorityQueue<Integer> pq = new PriorityQueue<>(
                (a,b) -> map.get(a) - map.get(b)
        );

        for (int num : map.keySet()){
            pq.add(num);
            if(pq.size() > k) {
                pq.poll();
            }
        }

        int[] ans = new int[k];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = pq.poll();
        }
        return ans;
    }
    public static void main(String[] args) {
        int[] nums = {1,1,1,2,2,3};
        int k = 2;
        int[] result = topKFrequent(nums,k);
        System.out.println(Arrays.toString(result));
    }
}
