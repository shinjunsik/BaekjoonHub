class Solution {
        public int[] solution(int[] array, int[][] commands) {
            int[] result=new int[commands.length];

            for(int i=0;i<commands.length;i++) {
                int start=commands[i][0];
                int end=commands[i][1];
                int answer=commands[i][2];

                int[] array2=new int[end-start+1];
                int count=0;

                for(int j=start-1;j<end;j++) {
                    array2[count++]=array[j];
                }

                for(int k=0;k<array2.length-1;k++) {
                    for(int j=0;j<array2.length-1;j++) {
                        if(array2[j]>array2[j+1]) {
                            int no=array2[j];
                            array2[j]=array2[j+1];
                            array2[j+1]=no;
                        }
                    }
                }

                result[i]=array2[answer-1];
            }

            return result;
        }
    }