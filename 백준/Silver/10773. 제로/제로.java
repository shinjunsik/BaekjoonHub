import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      int n=Integer.parseInt(br.readLine());
      ArrayList<Integer> list=new ArrayList<Integer>();
      int index=0, sum=0;
      
      for(int i=0;i<n;i++) {
        int num=Integer.parseInt(br.readLine());
        if(num==0) list.remove(--index);
        else {
          list.add(num);
          index++;
        }
      }
      for(int i:list) sum+=i;
      bw.write(sum+"");
      bw.flush();
      bw.close();
  }
}