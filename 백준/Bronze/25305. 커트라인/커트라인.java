import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt(), k=sc.nextInt();
      int[] score=new int[n];
      for(int i=0;i<n;i++) score[i]=sc.nextInt();
      sc.close();
      
      for(int i=0;i<n;i++) {
        for(int j=0;j<n-1;j++) {
          if(score[j]<score[j+1]) {
            int s=score[j];
            score[j]=score[j+1];
            score[j+1]=s;
          }
        }
      }
      System.out.println(score[k-1]);
  }
}