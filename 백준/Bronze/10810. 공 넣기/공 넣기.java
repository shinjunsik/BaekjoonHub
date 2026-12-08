import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(), m=sc.nextInt();
        int no[]=new int[n];
        for(int i=0;i<m;i++) {
            int n1=sc.nextInt(), n2=sc.nextInt(),n3=sc.nextInt();
            for(int j=n1-1;j<n2;j++) no[j]=n3;
        }
        for(int i=0;i<n;i++) System.out.print(no[i]+" ");
        
        sc.close();
    }
}