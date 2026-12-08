import java.util.*;
import java.io.*;

public class Main {
  static int n;
  static int[] n1;
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      StringTokenizer st=null;
      n=Integer.parseInt(br.readLine());
      st=new StringTokenizer(br.readLine());
      n1=new int[n];
      for(int i=0;i<n;i++) {
        n1[i]=Integer.parseInt(st.nextToken());
      }
      Arrays.sort(n1);
      int m=Integer.parseInt(br.readLine());
      st=new StringTokenizer(br.readLine());
      for(int i=0;i<m;i++) {
        int no=Integer.parseInt(st.nextToken());
        bw.write(search(no)+" ");
      }
      
      br.close();
      bw.flush();
      bw.close();
  }
  
  public static int search(int no) {
    int left=0;
    int right=n-1;
    while(left<=right) {
      int middle=(left+right)/2;
      int value=n1[middle];
      if(no>value) left=middle+1;
      else if(no<value) right=middle-1;
      else return 1;
    }
    return 0;
  }
}