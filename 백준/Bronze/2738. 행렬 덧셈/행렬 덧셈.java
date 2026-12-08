import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt(), n2=sc.nextInt();
        int[][] a=new int[n1][n2], b=new int[n1][n2];
        for(int i=0;i<n1;i++) {
            for(int j=0;j<n2;j++) a[i][j]=sc.nextInt();
        }
        for(int i=0;i<n1;i++) {
            for(int j=0;j<n2;j++) b[i][j]=sc.nextInt();
        }
        
        for(int i=0;i<n1;i++) {
            for(int j=0;j<n2;j++) System.out.print((a[i][j]+b[i][j])+" ");
            System.out.println();
        }
        
        sc.close();
    }
}