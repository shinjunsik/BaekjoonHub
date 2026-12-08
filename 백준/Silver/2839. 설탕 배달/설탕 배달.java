import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int w=sc.nextInt();
      int min=w;
      for(int i=0;i<=1667;i++) {
        for(int j=0;j<=1000;j++){
          if(3*i+5*j==w) if(i+j<min) min=i+j;
        }
      }
      if(min==w) min=-1;
      System.out.println(min);
  }
}