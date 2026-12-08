import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n[]=new int[30];
        for(int i=0;i<30;i++) n[i]=i+1;
        for(int i=0;i<28;i++) {
            int n1=sc.nextInt()-1;
            n[n1]=0;
        }
        for(int i=0;i<30;i++) if(n[i]!=0) System.out.println(n[i]);
        
        sc.close();
    }
}