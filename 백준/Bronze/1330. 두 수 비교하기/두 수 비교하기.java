import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n1=scanner.nextInt(), n2=scanner.nextInt();
        
        if(n1>n2)
            System.out.println(">");
        else if(n2>n1)
            System.out.println("<");
        else
            System.out.println("==");
            
        scanner.close();
    }
}