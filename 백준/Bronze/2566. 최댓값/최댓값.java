import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] n=new int[9][9];
        int n1=0,n2=0,best=0;
        for(int i=0;i<9;i++) {
            for(int j=0;j<9;j++) n[i][j]=sc.nextInt();
        }
        for(int i=0;i<9;i++) {
            for(int j=0;j<9;j++) {
                if(n[i][j]>=best) {
                    n1=i+1;
                    n2=j+1;
                    best=n[i][j];
                }
            }
        }
        System.out.println(best+"\n"+n1+" "+n2);
        
        sc.close();
    }
}