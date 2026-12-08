import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] n=new int[3];
        int max=0, s=0,sum=0;
        for(int i=0;i<3;i++) {
            n[i]=sc.nextInt();
            if(n[i]>max) {
                max=n[i];
                s=i;
                continue;
            }
        }
        for(int i=0;i<3;i++) {
            if(i!=s) sum+=n[i];
        }
        if(max>=sum) max=sum-1;
        System.out.println(max+sum);
        
        sc.close();
    }
}