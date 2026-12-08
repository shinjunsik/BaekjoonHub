import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=sc.nextInt(), n2=sc.nextInt(), n3=sc.nextInt();
        String k=null;
        if(n1+n2+n3!=180) {
            System.out.println("Error");
            System.exit(0);
        }
        if(n1==n2) {
            if(n1==n3) k="Equilateral";
            else k="Isosceles";
        }
        else {
            if(n1==n3||n2==n3) k="Isosceles";
            else k="Scalene";
        }
        System.out.println(k);
        
        sc.close();
    }
}