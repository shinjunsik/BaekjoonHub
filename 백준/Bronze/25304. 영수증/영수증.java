import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        
        int p=in.nextInt(), n=in.nextInt(), n1=0,n2=0,sum=0;
        for(int i=0;i<n;i++) {
            n1=in.nextInt();
            n2=in.nextInt();
            sum+=(n1*n2);
        }
        if(p==sum) System.out.println("Yes");
        else System.out.println("No");
        
        in.close();
    }
}