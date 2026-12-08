import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int[] no=new int[n];
      for(int i=0;i<n;i++) no[i]=sc.nextInt();
      sc.close();
      
      for(int i=0;i<n;i++) {
        for(int j=0;j<n-1;j++) {
          if(no[j]>no[j+1]) {
            int s=no[j];
            no[j]=no[j+1];
            no[j+1]=s;
          }
        }
      }
      
      for(int i=0;i<n;i++) System.out.println(no[i]);
  }
}