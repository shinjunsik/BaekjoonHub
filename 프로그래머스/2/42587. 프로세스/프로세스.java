import java.util.*;

class Solution {
    public int solution(int[] priorities, int location) {
            Queue queue=new LinkedList();
            PriorityQueue pq=new PriorityQueue(Collections.reverseOrder());
            int num=priorities[location];
            int count=0;

            for(int i=0;i<priorities.length;i++) {
                queue.add(priorities[i]);
                pq.add(priorities[i]);
            }

            while(!pq.isEmpty()) {
                int no= (int) pq.poll();

                while(!queue.isEmpty()) {
                    int qn=(int)queue.poll();
                    if(qn==no) {
                        if(num==qn&&location==0) {
                            return count+1;
                        }
                        count++;
                        location--;
                        if(location<0) {
                            location= queue.size()-1;
                        }
                        break;
                    }
                    queue.add(qn);
                    location--;
                    if(location<0) {
                        location=queue.size()-1;
                    }
                }
            }
            return count;
        }
}