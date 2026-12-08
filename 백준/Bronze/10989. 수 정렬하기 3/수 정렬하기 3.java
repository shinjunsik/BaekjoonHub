import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      int n=Integer.parseInt(br.readLine());
      int[] no=new int[n];
      for(int i=0; i<n;i++) no[i]=Integer.parseInt(br.readLine());
      Arrays.sort(no);
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      for(int i=0;i<n;i++) {
        bw.write(no[i]+"");
        bw.newLine();
      }
      bw.flush();
      bw.close();
  }
}