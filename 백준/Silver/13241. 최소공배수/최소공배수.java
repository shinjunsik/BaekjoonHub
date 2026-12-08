import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=new StringTokenizer(br.readLine());
      Long a=Long.parseLong(st.nextToken()), b=Long.parseLong(st.nextToken());
      Long multiple=a;
      while(true) {
        if(multiple%b==0) break;
        multiple+=a;
      }
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      bw.write(multiple+"");
      bw.flush();
      bw.close();
  }
}