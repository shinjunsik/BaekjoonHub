import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=new StringTokenizer(br.readLine());
      int n=Integer.parseInt(st.nextToken()), m=Integer.parseInt(st.nextToken());
      HashMap<String,Integer> list=new HashMap<>(n);
      for(int i=0;i<n;i++) list.put(br.readLine(), 1);
      ArrayList<String> know=new ArrayList<>();
      for(int i=0;i<m;i++) {
        String s=br.readLine();
        if(list.containsKey(s)) know.add(s);
      }
      br.close();
      Collections.sort(know);
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      bw.write(know.size()+"\n");
      for(String i:know) bw.write(i+"\n");
      bw.flush();
      bw.close();
  }
}