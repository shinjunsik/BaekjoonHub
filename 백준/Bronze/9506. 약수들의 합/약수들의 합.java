import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        while(true) {
            int n=sc.nextInt(), j=-1,sum=0;
            if(n==-1) break;
            int[] no=new int[n];
            for(int i=1;i<n;i++) {
                if(n%i==0) {
                    no[++j]=i;
                    sum+=i;
                }
            }
            if(sum==n) {
                System.out.print(n+" = ");
                for(int i=0;i<j;i++) System.out.print(no[i]+" + ");
                System.out.println(no[j]);
            }
            else System.out.println(n+" is NOT perfect.");
        }
        
        sc.close();
    }
}