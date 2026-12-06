package Hashing;


import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {
    public int longest(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int num : nums) {
            set.add(num);
        }
        int len = 0;
        for(int num : set) {
            if(!set.contains(num - 1)) {
                int curr = num;
                int streak = 1;
                while (set.contains(curr + 1)) {
                    curr++;
                    streak++;
                }
                len = Math.max(len,streak);
            }
        }
        return len;
    }
    public static void main(String[] args) {
        int[] nums = {100,4,200,1,3,2};
        LongestConsecutiveSequence longestSequence = new LongestConsecutiveSequence();
        int ans = longestSequence.longest(nums);
        System.out.println("Length of Longest Common Sequence : " + ans);
    }
}
