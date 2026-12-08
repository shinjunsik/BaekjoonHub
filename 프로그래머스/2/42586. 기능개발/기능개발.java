import java.util.*;

class Solution {
    public int[] solution(int[] progresses, int[] speeds) {
            List<Integer> day=new ArrayList<>();

            for(int i=0;i< progresses.length;i++) {
                int num=(100-progresses[i])/speeds[i];
                num=(100-progresses[i])%speeds[i]==0?num:num+1;

                day.add(num);
            }

            List<Integer> answer=new ArrayList<>();

            int date=day.get(0);
            int count=1;
            for(int i=1;i<day.size();i++) {
                if(day.get(i)>date) {
                    date=day.get(i);
                    answer.add(count);
                    count=1;
                } else {
                    count++;
                }
            }
            answer.add(count);

            return answer.stream().mapToInt(Integer::intValue).toArray();
        }
}