import java.util.*;

public class Main {
    public static void main(String[] args) {
      Scanner sc=new Scanner(System.in);
      int a=sc.nextInt(), b=sc.nextInt(), c=sc.nextInt(), d=sc.nextInt(), e=sc.nextInt(), f=sc.nextInt();
      for(int i=-999;i<=999;i++) for(int j=-999;j<=999;j++) if(a*i+b*j==c && d*i+e*j==f) System.out.println(i+" "+j);
      sc.close();
  }
}