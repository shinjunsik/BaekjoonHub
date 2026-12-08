import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=null;
      int n=Integer.parseInt(br.readLine());
      HashSet<String> list=new HashSet<String>();
      for(int i=0;i<n;i++) {
        st=new StringTokenizer(br.readLine());
        String name=st.nextToken();
        String action=st.nextToken();
        if (action.equals("enter")) list.add(name);
        else list.remove(name);
      }
      ArrayList<String> log=new ArrayList<>(list);
      Collections.sort(log, Collections.reverseOrder());
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      for(String name:log) {
        bw.write(name);
        bw.newLine();
      }
      bw.flush();
      bw.close();
  }
}