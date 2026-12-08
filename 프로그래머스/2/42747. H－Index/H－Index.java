import java.util.Arrays;

class Solution {
    public int solution(int[] citations) {
        Arrays.sort(citations);
            int n=citations[citations.length-1];

            for(int i=n;i>=1;i--) {
                int count=0;
                for(int num:citations) {
                    if(num>=i) {
                        count++;
                    }
                }

                if(count>=i) {
                    return i;
                }
            }
            return 0;
    }
}