import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
      BufferedReader br=new BufferedReader(new InputStreamReader(System.in));
      StringTokenizer st=new StringTokenizer(br.readLine());
      int num1=Integer.parseInt(st.nextToken()), den1=Integer.parseInt(st.nextToken());
      st=new StringTokenizer(br.readLine());
      int num2=Integer.parseInt(st.nextToken()), den2=Integer.parseInt(st.nextToken());
      br.close();
      
      int multiple=den1;
      while(true) {
        if(multiple%den2==0) break;
        multiple+=den1;
      }
      num1=num1*(multiple/den1);
      num2=num2*(multiple/den2);
      int num=num1+num2;
      
      int i=1;
      while(true) {
        if(num%i==0&&multiple%i==0) {
          num/=i;
          multiple/=i;
          i=1;
        }
        else if(i>num||i>multiple) break;
        i++;
      }
      
      BufferedWriter bw=new BufferedWriter(new OutputStreamWriter(System.out));
      bw.write(num+" "+multiple);
      bw.flush();
      bw.close();
  }
}