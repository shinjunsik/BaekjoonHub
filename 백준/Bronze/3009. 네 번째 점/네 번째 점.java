import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] n=new int[4][2];
        for(int i=0;i<3;i++) {
            n[i][0]=sc.nextInt();
            n[i][1]=sc.nextInt();
        }
        if(n[0][0]==n[1][0]) n[3][0]=n[2][0];
        else {
            if(n[0][0]==n[2][0]) n[3][0]=n[1][0];
            else n[3][0]=n[0][0];
        }
        
        if(n[0][1]==n[1][1]) n[3][1]=n[2][1];
        else {
            if(n[0][1]==n[2][1]) n[3][1]=n[1][1];
            else n[3][1]=n[0][1];
        }
        
        System.out.println(n[3][0]+" "+n[3][1]);
        
        sc.close();
    }
}