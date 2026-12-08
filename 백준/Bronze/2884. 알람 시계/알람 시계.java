import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int h=scanner.nextInt(), m1=scanner.nextInt();
        if (m1<45) {
            h--;
            m1=60-(45-m1);
            if(h<0) h=23;
            
            System.out.println(h +" "+ m1);
        }
        else{
            System.out.println(h +" "+ (m1-45));
        }
            
        scanner.close();
    }
}