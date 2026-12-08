import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Long n=sc.nextLong(),n1=1L, n2, no=1L;
        while(n>n1) {
            n2=6*no;
            n1+=n2;
            no++;
        }
        System.out.println(no);
        
        sc.close();
    }
}