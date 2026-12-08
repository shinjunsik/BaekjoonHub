import java.util.Scanner;


class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        char[][] c=new char[5][15];
        int[] n=new int[5];
        for(int i=0;i<5;i++) {
            String s=sc.next();
            n[i]=s.length();
            for(int j=0;j<n[i];j++) {
                c[i][j]=s.charAt(j);
            }
        }
        for(int i=0;i<15;i++) {
            for(int j=0;j<5;j++) {
                if(n[j]<(i+1)) continue;
                System.out.print(c[j][i]);
            }
        }
        
        sc.close();
    }
}