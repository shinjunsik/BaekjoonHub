import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      int n=Integer.parseInt(br.readLine()), count=0;
      int[] no=new int[10];
      while(n>0) {
        no[count++]=n%10;
        n/=10;
      }
      Arrays.sort(no,0,count);
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      for(int i=count-1;i>=0;i--) bw.write(no[i]+"");
      bw.flush();
      bw.close();
  }
}