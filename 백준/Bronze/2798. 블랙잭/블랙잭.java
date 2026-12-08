import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt(), m=sc.nextInt(), max=0;
      int[] no=new int[n];
      for(int i=0;i<n;i++) no[i]=sc.nextInt();
      for(int i=0;i<(n-2);i++) {
        for(int j=i+1;j<n-1;j++) {
          for(int k=j+1;k<n;k++) {
            int n1=no[i]+no[j]+no[k];
            if(n1>max && n1<=m) max=n1;
          }
        }
      }
      System.out.println(max);
      
      sc.close();
  }
}