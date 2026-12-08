import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int h=scanner.nextInt(), m1=scanner.nextInt(), m2=scanner.nextInt();
        int m=m1+m2;
        while(m>=60) {
            h++;
            m-=60;
        }
        if(h>=24) {
            h-=24;
        }
        System.out.println(h+" "+m);
            
        scanner.close();
    }
}