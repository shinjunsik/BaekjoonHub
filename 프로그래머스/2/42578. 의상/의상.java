import java.util.HashMap;
import java.util.Map;

class Solution {
    public int solution(String[][] clothes) {
        Map<String, Integer> wear=new HashMap<>();

            for(int i=0;i<clothes.length;i++) {
                wear.put(clothes[i][1],wear.getOrDefault(clothes[i][1], 0)+1);
            }


            int result=1;
            for(int num:wear.values()) {
                result*=num+1;
            }

            return result-1;
    }
}