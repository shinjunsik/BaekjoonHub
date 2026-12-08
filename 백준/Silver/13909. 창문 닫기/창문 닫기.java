import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      int n=Integer.parseInt(br.readLine());
      
      int count=(int)Math.sqrt(n);
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      bw.write(count+"");
      bw.flush();
      bw.close();
  }
}