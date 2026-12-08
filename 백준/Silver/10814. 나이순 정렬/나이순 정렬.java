import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=null;
      int n=Integer.parseInt(br.readLine());
      String[][] member=new String[n][2];
      for(int i=0;i<n;i++) {
        st=new StringTokenizer(br.readLine());
        member[i][0]=st.nextToken();
        member[i][1]=st.nextToken();
      }
      br.close();
      int[][] no=new int[n][2];
      for(int i=0;i<n;i++) {
        no[i][0]=Integer.parseInt(member[i][0]);
        no[i][1]=i;
      }
      Arrays.sort(no, Comparator.comparingInt((int[] o)->o[0]));
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      for(int i=0;i<n;i++) {
        bw.write(member[no[i][1]][0]+" "+member[no[i][1]][1]+"\n");
      }
      bw.flush();
      bw.close();
  }
}