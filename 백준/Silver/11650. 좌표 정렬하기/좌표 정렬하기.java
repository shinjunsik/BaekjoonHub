import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=null;
      int n=Integer.parseInt(br.readLine());
      int[][] coordinate=new int[n][2];
      for(int i=0;i<n;i++) {
        st=new StringTokenizer(br.readLine());
        coordinate[i][0]=Integer.parseInt(st.nextToken());
        coordinate[i][1]=Integer.parseInt(st.nextToken());
      }
      Arrays.sort(coordinate, Comparator.comparingInt((int[] o)->o[1]));
      Arrays.sort(coordinate, Comparator.comparingInt((int[] o)->o[0]));
      
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      for(int i=0;i<n;i++) {
        bw.write(coordinate[i][0]+" ");
        bw.write(coordinate[i][1]+" ");
        bw.newLine();
      }
      bw.flush();
      bw.close();
  }
}