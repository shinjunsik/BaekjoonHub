import java.util.*;

class Solution {
    public int[] solution(int[] prices) {
            int[] answer=new int[prices.length];

            List<Integer> list=new ArrayList<>();

            for(int i=0;i<prices.length;i++) {
                list.add(prices[i]);
            }

            for(int i=0;i<list.size();i++) {

                for(int j=i+1;j<list.size();j++) {
                    answer[i]++;
                    if(list.get(i)>list.get(j)) {
                        break;
                    }
                }

            }

            return answer;
        }
}