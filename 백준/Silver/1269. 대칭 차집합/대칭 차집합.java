import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=new StringTokenizer(br.readLine());
      int n=Integer.parseInt(st.nextToken()), m=Integer.parseInt(st.nextToken());
      HashSet<Integer> list=new HashSet<>();
      st=new StringTokenizer(br.readLine());
      for(int i=0;i<n;i++) list.add(Integer.parseInt(st.nextToken()));
      st=new StringTokenizer(br.readLine());
      for(int i=0;i<m;i++) {
        int num=Integer.parseInt(st.nextToken());
        if(list.contains(num)) list.remove(num);
        else list.add(num);
      }
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      bw.write(list.size()+"");
      bw.flush();
      bw.close();
  }
}