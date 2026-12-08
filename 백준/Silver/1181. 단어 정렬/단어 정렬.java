import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      int n=Integer.parseInt(br.readLine());
      String[] s=new String[n];
      for(int i=0;i<n;i++) s[i]=br.readLine();
      HashSet<String> hashSet=new HashSet<>(Arrays.asList(s));
      String[] result=hashSet.toArray(new String[0]);
      
      Arrays.sort(result);
      Arrays.sort(result, (String s1, String s2)->s1.length() -s2.length());
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      for(int i=0;i<result.length;i++) {
        bw.write(result[i]+"\n");
      }
      bw.flush();
      bw.close();
  }
}