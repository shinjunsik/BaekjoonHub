import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(), k=sc.nextInt(),j=0;
        int[] no=new int[n];
        for(int i=1;i<=n;i++) {
            if(n%i==0) no[j++]=i;
        }
        if(j<k) System.out.println("0");
        else System.out.println(no[k-1]);
        
        sc.close();
    }
}