import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.StringTokenizer;
import java.io.IOException;

class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader bf=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter br=new BufferedWriter(new OutputStreamWriter(System.out));
        StringTokenizer st;
        int t=Integer.parseInt(bf.readLine());
        int n[]=new int[t],n1,n2;
        
        for(int i=0;i<t;i++) {
            st=new StringTokenizer(bf.readLine());
            n1=Integer.parseInt(st.nextToken());
            n2=Integer.parseInt(st.nextToken());
            br.write("Case #"+(i+1)+ ": "+n1+" + "+n2+" = "+(n1+n2)+"\n");
        }
        
        br.close();
    }
}