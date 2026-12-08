import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int m=0;
      for(int i=1;i<n;i++) {
        int sum=i%10+i, n1=i/10;
        while(true) {
          sum+=n1%10;
          if(n1/10==0) break;
          n1/=10;
        }
        if(sum==n) {
          m=i;
          break;
        }
      }
      System.out.println(m);
      
      sc.close();
  }
}