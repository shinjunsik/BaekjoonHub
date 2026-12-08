import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=null;
      int n=Integer.parseInt(br.readLine());
      HashMap<Integer,Integer> no=new HashMap<>();
      st=new StringTokenizer(br.readLine());
      for(int i=0;i<n;i++) {
        int num=Integer.parseInt(st.nextToken());
        if(no.containsKey(num)!=true) no.put(num, 1);
        else no.put(num, no.get(num)+1);
      }
      int m=Integer.parseInt(br.readLine());
      int[] list=new int[m];
      st=new StringTokenizer(br.readLine());
      for(int i=0;i<m;i++) {
        int n1=Integer.parseInt(st.nextToken());
        if(no.get(n1)==null) list[i]=0;
        else list[i]=no.get(n1);
      }
      br.close();
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      for(int i=0;i<m;i++) {
        bw.write(list[i]+" ");
      }
      bw.flush();
      bw.close();
  }
}