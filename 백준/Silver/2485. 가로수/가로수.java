import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      int n=Integer.parseInt(br.readLine());
      int[] space=new int[n];
      for(int i=0;i<n;i++) space[i]=Integer.parseInt(br.readLine());
      br.close();
      
      int[] distance=new int[n-1];
      for(int i=0;i<n-1;i++) distance[i]=space[i+1]-space[i];
      int gcd=getGCD(distance[0],distance[1]);
      for(int i=2;i<n-1;i++) gcd=getGCD(gcd,distance[i]);
      
      int num=(space[n-1]-space[0])/gcd-n+1;
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      bw.write(num+"");
      bw.flush();
      bw.close();
  }
  
  public static int getGCD(int n1,int n2){
    if(n1%n2==0) return n2;
    else return getGCD(n2,n1%n2);
  }
}