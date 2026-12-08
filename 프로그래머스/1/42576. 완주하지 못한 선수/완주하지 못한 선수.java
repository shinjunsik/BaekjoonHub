import java.util.HashMap;
import java.util.Map;

class Solution {
    public String solution(String[] participant, String[] completion) {
            Map<String, Integer> pm=new HashMap<>();

            for(String p:participant) {
                if(pm.containsKey(p)) {
                    pm.put(p,pm.get(p)-1);
                } else {
                    pm.put(p,0);
                }
            }

            for(String c:completion) {
                if(pm.get(c)==0) {
                    pm.remove(c);
                } else {
                    pm.put(c,pm.get(c)+1);
                }
            }

            for(String answer: pm.keySet()) {
                if(pm.get(answer)<=0) {
                    return answer;
                }
            }
            return null;

        }
}