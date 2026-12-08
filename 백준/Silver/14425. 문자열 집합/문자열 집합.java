import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=new StringTokenizer(br.readLine());
      int n=Integer.parseInt(st.nextToken()), m=Integer.parseInt(st.nextToken());
      String[] s=new String[n], c=new String[m];
      for(int i=0;i<n;i++) s[i]=br.readLine();
      for(int i=0;i<m;i++) c[i]=br.readLine();
      br.close();
      
      int no=0;
      for(int i=0;i<m;i++) {
        for(int j=0;j<n;j++) if(c[i].equals(s[j])) no++;
      }
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      bw.write(no+"");
      bw.flush();
      bw.close();
  }
}