import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(),sum=0;
        String a=sc.next();
        for(int i=0;i<n;i++) {
            int n1=a.charAt(i)-'0';
            sum+=n1;
        }
        System.out.println(sum);
        
        sc.close();
    }
}