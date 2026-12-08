import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        int[][] c=new int[t][4];
        for(int i=0;i<t;i++) {
            int n=sc.nextInt();
            c[i][0]=n/25;
            n%=25;
            c[i][1]=n/10;
            n%=10;
            c[i][2]=n/5;
            c[i][3]=n%5;
        }
        for(int i=0;i<t;i++) {
            for(int j=0;j<4;j++) System.out.print(c[i][j]+" ");
            System.out.println();
        }
        
        sc.close();
    }
}