import java.util.*;
import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n = Integer.parseInt(st.nextToken()), m = Integer.parseInt(st.nextToken());
        
        String[] list = new String[n];
        Map<String, Integer> indexMap = new HashMap<>();
        
        for (int i = 0; i < n; i++) {
            list[i] = br.readLine();
            indexMap.put(list[i], i + 1); 
        }
        
        String[] answer = new String[m];
        for (int i = 0; i < m; i++) {
            String s = br.readLine();
            if (s.matches("[+-]?\\d*(\\.\\d+)?")) {
                answer[i] = list[Integer.parseInt(s) - 1];
            } else {
                answer[i] = String.valueOf(indexMap.getOrDefault(s, -1)); // Return -1 if not found
            }
        }
        
        br.close();
        
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));
        for (int i = 0; i < m; i++) {
            bw.write(answer[i] + "\n");
        }
        bw.flush();
        bw.close();
    }
}