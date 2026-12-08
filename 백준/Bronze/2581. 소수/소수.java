import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int m=sc.nextInt(), n=sc.nextInt();
        int min=n, sum=0;
        if(m==1) m++;
        for(int i=m;i<=n;i++) {
            int no=0;
            for(int j=2;j<i;j++) {
                if(i%j==0) {
                    no=-1;
                    break;
                }
            }
            if(no==-1) continue;
            sum+=i;
            if(i<min) min=i;
        }
        if(sum==0) System.out.println("-1");
        else System.out.print(sum+"\n"+min);
        
        sc.close();
    }
}