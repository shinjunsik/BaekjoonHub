import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=null;
      int t=Integer.parseInt(br.readLine());
      int[] multiple=new int[t];
      for(int i=0;i<t;i++) {
        st=new StringTokenizer(br.readLine());
        int a=Integer.parseInt(st.nextToken()), b=Integer.parseInt(st.nextToken());
        int m=a;
        while(true) {
          if(m%b==0) break;
          m+=a;
        }
        multiple[i]=m;
      }
      br.close();
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      for(int num:multiple) bw.write(num+"\n");
      bw.flush();
      bw.close();
  }
}