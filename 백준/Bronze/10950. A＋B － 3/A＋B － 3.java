import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        
        int T=in.nextInt(),n1=0,n2=0;
        int n[]=new int[T];
        for(int i=0; i<T;i++) {
            n1=in.nextInt();
            n2=in.nextInt();
            n[i]=n1+n2;
        }
        for (int i=0;i<T;i++) System.out.println(n[i]);
        
        in.close();
    }
}