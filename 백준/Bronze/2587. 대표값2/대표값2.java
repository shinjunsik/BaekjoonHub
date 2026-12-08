import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int[] n=new int[5];
      int sum=0;
      for(int i=0;i<5;i++) {
        n[i]=sc.nextInt();
        sum+=n[i];
      }
      sc.close();
      
      int average=sum/5;
      for(int i=0;i<5;i++) {
        for(int j=0;j<4;j++) {
          if(n[j]>n[j+1]) {
            int s=n[j];
            n[j]=n[j+1];
            n[j+1]=s;
          }
        }
      }
      int medium=n[2];
      System.out.println(average+"\n"+medium);
  }
}