import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int sum=0;
        int[][] s=new int[101][101];
        for(int i=0;i<n;i++) {
            int n1=sc.nextInt();
            int n2=sc.nextInt();
            for(int j=0;j<10;j++) {
                for(int k=0;k<10;k++) {
                    if(s[n1+j][n2+k]==0){
                        sum++;
                        s[n1+j][n2+k]=1;
                    }
                }
            }
        }
        
        System.out.println(sum);
        
        sc.close();
    }
}