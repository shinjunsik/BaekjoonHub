import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(), m=sc.nextInt();
        int no[]=new int[n];
        for(int i=0;i<n;i++) no[i]=i+1;
        for(int i=0;i<m;i++) {
            int n1=sc.nextInt()-1, n2=sc.nextInt()-1;
            if(n1==n2) continue;
            for(int j=0;j<n;j++) {
                int n3=no[n1];
                no[n1]=no[n2];
                no[n2]=n3;
                if((++n1)>=(--n2)) break;
            }
        }
        for(int i=0;i<no.length;i++) System.out.print(no[i]+" ");
        
        sc.close();
    }
}