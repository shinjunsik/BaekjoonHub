import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      int t=Integer.parseInt(br.readLine()), best=0;
      int[] n=new int[t];
      for(int i=0;i<t;i++) {
        n[i]=Integer.parseInt(br.readLine());
        if(n[i]>best) best=n[i];
      }
      br.close();
      
      ArrayList<Integer> list=new ArrayList<>();
      list=getprime(best);
      Set<Integer> pl=new HashSet<>(list);
      
      for(int i=0;i<t;i++) {
        int count=0;
        for(int j=2;j<=n[i]/2;j++) {
          if(pl.contains(j)&&pl.contains(n[i]-j)) count++;
        }
        bw.write(count+"\n");
      }
      
      bw.flush();
      bw.close();
  }
  
  
  public static ArrayList<Integer> getprime(int no) {
    ArrayList<Integer> prime=new ArrayList<>();
    for(int i=1;i<no;i++) {
      if(i==2||i==3) {
        prime.add(i);
        continue;
      }
      else if(i<2) continue;
      boolean p=true;
      for(int j=2;j<=Math.sqrt(i);j++) if(i%j==0) {
        p=false;
        break;
      }
      if(p==true) prime.add(i);
    }
    return prime;
  }
}