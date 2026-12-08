import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] p=new int[n][2];
        int[] max={0,0}, min={0,0};
        for(int i=0;i<n;i++) {
            p[i][0]=sc.nextInt();
            p[i][1]=sc.nextInt();
        }
        max[0]=p[0][0];
        max[1]=p[0][1];
        min[0]=p[0][0];
        min[1]=p[0][1];
        for(int i=0;i<n;i++) {
            if(p[i][0]>max[0]) max[0]=p[i][0];
            if(p[i][0]<min[0]) min[0]=p[i][0];
            
            if(p[i][1]>max[1]) max[1]=p[i][1];
            if(p[i][1]<min[1]) min[1]=p[i][1];
        }
        System.out.println((max[0]-min[0])*(max[1]-min[1]));
        
        sc.close();
    }
}