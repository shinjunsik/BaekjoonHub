import java.util.*;

class Solution {
    public int solution(int bridge_length, int weight, int[] truck_weights) {
            Queue<Integer> truck=new LinkedList<>();
            Queue<Integer> bye=new LinkedList<>();
            Queue<Integer> bridge=new LinkedList<>();
            int second=0;

            for(int i=0;i<truck_weights.length;i++) {
                truck.add(truck_weights[i]);
            }

            while(!truck.isEmpty()||!bridge.isEmpty()) {
                int bn=0;
                if(!bye.isEmpty()) {
                    bn=bye.peek();
                    if(bn==second) {
                        bn=bye.poll();
                        weight+=bridge.poll();
                    }
                }

                int tn=0;
                if(!truck.isEmpty()) {
                    tn=truck.peek();
                    if(tn<=weight) {
                        tn=truck.poll();
                        int sc=bridge_length+second;
                        bridge.add(tn);
                        bye.add(sc);
                        weight-=tn;
                    }
                }
                second++;
            }


            return second;
        }
}