import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      int n=Integer.parseInt(br.readLine());
      Long[] num=new Long[n];
      for(int i=0;i<n;i++) num[i]=nextprime(Long.parseLong(br.readLine()));
      br.close();
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      for(Long i:num) bw.write(i+"\n");
      bw.flush();
      bw.close();
  }
  
  public static Long nextprime(Long no) {
    if(no<=2) return 2L;
    else if(no==3) return 3L;
    while(true) {
      boolean prime=true;
      for(int i=2;i<=Math.sqrt(no);i++) if(no%i==0) {
        prime=false;
        break;
      }
      if(prime==true) return no;
      no++;
    }
  }
}