import java.util.Scanner;

class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a= scanner.nextInt(), b= scanner.nextInt();
        System.out.println((a*((b%10)/1)));
        System.out.println((a*((b%100)/10)));
        System.out.println((a*((b%1000)/100)));
        System.out.println((a*b));
        
        scanner.close();
    }
}