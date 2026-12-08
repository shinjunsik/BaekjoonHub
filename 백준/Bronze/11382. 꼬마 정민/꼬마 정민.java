import java.util.Scanner;

class Main {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Long a=0L, b=0L, c=0L;
        a= scanner.nextLong();
        b= scanner.nextLong();
        c= scanner.nextLong();
        Long sum =0L;
        sum= a+b+c;
        System.out.println(sum);
        
        scanner.close();
    }
}