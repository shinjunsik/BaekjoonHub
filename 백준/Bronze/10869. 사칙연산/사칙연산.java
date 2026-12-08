import java.util.Scanner;

class Main {
    
    public static int sum(int n, int m) {
        return n+m;
    }
    
    public static int difference(int n, int m) {
        return n-m;
    }
    
    public static int times(int n, int m) {
        return n*m;
    }
    
    public static int portion(int n, int m) {
        return n/m;
    }
    
    public static int rest(int n, int m) {
        return n%m;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n1=scanner.nextInt();
        int n2=scanner.nextInt();
        int s= sum(n1, n2), d=difference(n1, n2), p=portion(n1, n2), t=times(n1,n2), r=rest(n1,n2);
        System.out.println(s);
        System.out.println(d);
        System.out.println(t);
        System.out.println(p);
        System.out.println(r);
        
        scanner.close();
    }
}