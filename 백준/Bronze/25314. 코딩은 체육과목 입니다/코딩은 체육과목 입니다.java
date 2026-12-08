import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        
        int n=in.nextInt();
        int n1=n/4;
        for(int i=0; i<n1;i++) System.out.print("long ");
        System.out.println("int");
        
        in.close();
    }
}