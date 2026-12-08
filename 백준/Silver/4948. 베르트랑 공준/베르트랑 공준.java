import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      ArrayList<Integer> list=new ArrayList<>();
      while(true){
        int n=Integer.parseInt(br.readLine());
        if(n==0) break;
        list.add(n);
      }
      br.close();
      
      for(int i:list) bw.write(countprime(i)+"\n");
      bw.flush();
      bw.close();
  }
  
  public static int countprime(int a) {
    int num=0;
    for(int i=a+1;i<=a*2;i++) {
      boolean p=true;
      if(i==2||i==3) {
        num++;
        continue;
      }
      else if(i<2) continue;
      for(int j=2;j<=Math.sqrt(i);j++) {
        if(i%j==0) {
          p=false;
          break;
        }
      }
      if(p==true) num++;
    }
    return num;
  }
}