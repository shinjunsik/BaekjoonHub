import java.util.HashSet;
import java.util.Set;

class Solution {
    public int solution(int[] nums) {
        Set<Integer> numSet=new HashSet<>();

            for(int num:nums) {
                numSet.add(num);
            }

            return Math.min(numSet.size(), nums.length/2);
    }
}