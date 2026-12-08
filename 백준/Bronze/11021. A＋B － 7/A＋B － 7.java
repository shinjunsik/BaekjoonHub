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
        int n[]=new int[t];
        for(int i=0;i<t;i++) {
            st=new StringTokenizer(bf.readLine());
            n[i]=(Integer.parseInt(st.nextToken())+Integer.parseInt(st.nextToken()));
        }
        for(int i=0;i<t;i++) br.write("Case #"+(i+1)+ ": "+n[i]+"\n");
        
        br.close();
    }
}