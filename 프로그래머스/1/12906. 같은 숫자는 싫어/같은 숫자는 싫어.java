import java.util.*;

public class Solution {
    public int[] solution(int []arr) {
            List<Integer> stack=new ArrayList<>();

            int num=10;

            for(int n: arr) {
                if(num!=n) {
                    num=n;
                    stack.add(n);
                }
            }

            return stack.stream().mapToInt(Integer::intValue).toArray();
        }
}