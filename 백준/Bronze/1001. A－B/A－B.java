import java.util.Scanner;

class Main {
    
    public static int difference(int n, int m) {
        return n-m;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n1=scanner.nextInt();
        int n2=scanner.nextInt();
        int d=difference(n1,n2);
        System.out.print(d);
        
        scanner.close();
    }
}