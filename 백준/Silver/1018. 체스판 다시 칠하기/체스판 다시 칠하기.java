import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int n=sc.nextInt(), m=sc.nextInt(), min=64;
      String[] s=new String[n];
      for(int i=0;i<n;i++) {
        s[i]=sc.next();
      }
      
      //첫번째 칸을 그대로 놔두는 경우
      for(int i=0;i<=(n-8);i++) {
        for(int j=0;j<=(m-8);j++) {
          int p=0;
          for(int a=0;a<8;a++) {
            for(int b=0;b<8;b++) {
              if((a%2==0 && b%2==0)||(a%2!=0 &&b%2!=0)) {
                if((s[i].charAt(j))!=(s[a+i].charAt(b+j))) p++;
              }
              else if((a%2==0 && b%2!=0)||(a%2!=0&&b%2==0)){
                if((s[i].charAt(j))==(s[a+i].charAt(b+j))) p++;
              }
            }
          }
          if(p<min) min=p;
        }
      }
      
      //첫번째 칸을 다른 색으로 칠하는 경우
      for(int i=0;i<=(n-8);i++) {
        for(int j=0;j<=(m-8);j++) {
          int p=0;
          for(int a=0;a<8;a++) {
            for(int b=0;b<8;b++) {
              if((a%2==0 && b%2==0)||(a%2!=0 &&b%2!=0)) {
                if((s[i].charAt(j))==(s[a+i].charAt(b+j))) p++;
              }
              else if((a%2==0 && b%2!=0)||(a%2!=0&&b%2==0)){
                if((s[i].charAt(j))!=(s[a+i].charAt(b+j))) p++;
              }
            }
          }
          if(p<min) min=p;
        }
      }
      
      System.out.println(min);
      sc.close();
  }
}