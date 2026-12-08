import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt();
      int n1=0,a=100;
      while(true) {
        int n2=a;
        int[] no=new int[10];
        for(int i=0;i<10;i++) {
          if(n2/10==0&&n2%10==0) break;
          no[i]=n2%10;
          n2/=10;
        }
        for(int i=0;i<10;i++) {
          if(no[i]==6&&no[i+1]==6&&no[i+2]==6) {
            n1++;
            break;
          }
        }
        if(n1==n) {
          System.out.println(a);
          break;
        }
        a++;
        
      }
      
      sc.close();
  }
}