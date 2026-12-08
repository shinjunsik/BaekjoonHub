import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt(), y=sc.nextInt(), w=sc.nextInt(), h=sc.nextInt();
        int n1,n2;
        
        if(x>w-x) n1=w-x;
        else n1=x;
        
        if(y>h-y) n2=h-y;
        else n2=y;
        
        if(n1>n2) System.out.println(n2);
        else System.out.println(n1);
        
        sc.close();
    }
}