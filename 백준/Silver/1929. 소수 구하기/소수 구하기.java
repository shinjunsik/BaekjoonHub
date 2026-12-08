import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=new StringTokenizer(br.readLine());
      int n=Integer.parseInt(st.nextToken()), m=Integer.parseInt(st.nextToken());
      br.close();
      ArrayList<Integer> prime=getprime(n,m);
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      for(int i:prime) bw.write(i+"\n");
      bw.flush();
      bw.close();
  }
  
  public static ArrayList<Integer> getprime(int a, int b) {
    ArrayList<Integer> prime=new ArrayList<>();
    for(int i=a;i<=b;i++) {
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