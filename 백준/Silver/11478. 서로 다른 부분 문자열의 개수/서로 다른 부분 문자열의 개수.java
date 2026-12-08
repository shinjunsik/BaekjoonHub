import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      String s=br.readLine();
      br.close();
      HashSet<String> list=new HashSet<>();
      for(int i=0;i<s.length();i++) list.add(String.valueOf(s.charAt(i)));
      for(int i=0;i<s.length();i++) {
        for(int j=i+1;j<=s.length();j++) {
          list.add(s.substring(i,j));
        }
      }
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      bw.write(list.size()+"");
      bw.flush();
      bw.close();
  }
}