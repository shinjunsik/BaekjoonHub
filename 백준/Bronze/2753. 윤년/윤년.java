import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n1=scanner.nextInt(), n2=0;
        
        if(n1%4==0) {
            if(n1%400==0 || n1%100!=0)
                n2=1;
        }
        
        System.out.println(n2);
            
        scanner.close();
    }
}