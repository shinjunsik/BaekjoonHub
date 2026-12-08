import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n1=scanner.nextInt(), n2=scanner.nextInt(), n3=0;
        if(n1>0) {
            if (n2>0)   n3=1;
            else n3=4;
        }
        if (n1<0) {
            if (n2>0) n3=2;
            else n3=3;
        }
        System.out.println(n3);
            
        scanner.close();
    }
}