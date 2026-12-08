import java.util.*;
import java.io.*;

public class Main {
  static int index=0;
  static int[] rm;
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=null;
      int n=Integer.parseInt(br.readLine());
      int[] x=new int[n];
      int[] no=new int[n];
      st=new StringTokenizer(br.readLine());
      for(int i=0;i<n;i++) x[i]=Integer.parseInt(st.nextToken());
      br.close();
      
      Set<Integer> intHashSet=new HashSet<>();
      for(int i: x) intHashSet.add(i);
      rm=new int[intHashSet.size()];
      for(int i : intHashSet) rm[index++]=i;
      Arrays.sort(rm);
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      for(int i=0;i<n;i++) bw.write(value(x[i])+" ");
      bw.flush();
      bw.close();
  }
  
  public static int value(int num) {
    int left=0;
    int right=index-1;
    while(left<=right) {
      int middle=(left+right)/2;
      int mv=rm[middle];
      if(num>mv) left=middle+1;
      else if(num<mv) right=middle-1;
      else return middle;
    }
    return 0;
  }
}