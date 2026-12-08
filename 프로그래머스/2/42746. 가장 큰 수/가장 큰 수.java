import java.util.Arrays;

class Solution {
    public String solution(int[] numbers) {
        String[] numberString= new String[numbers.length];
            boolean zero=true;

            for(int i=0;i<numbers.length;i++) {
                numberString[i]=String.valueOf(numbers[i]);
                if(numbers[i]!=0 && zero) {
                    zero=false;
                }
            }
            if(zero) {
                return "0";
            }

            Arrays.sort(numberString, (s1,s2) -> (s2+s1).compareTo(s1+s2));

            StringBuilder sb=new StringBuilder();
            for (String s : numberString) {
                sb.append(s);
            }

            return sb.toString();
    }
}