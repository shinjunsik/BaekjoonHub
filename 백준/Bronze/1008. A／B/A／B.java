import java.util.Scanner;

class Main {
    
    public static double difference(double n, double m) {
        return n/m;
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double n1=scanner.nextInt();
        double n2=scanner.nextInt();
        double d=difference(n1,n2);
        System.out.println(d);
        
        scanner.close();
    }
}