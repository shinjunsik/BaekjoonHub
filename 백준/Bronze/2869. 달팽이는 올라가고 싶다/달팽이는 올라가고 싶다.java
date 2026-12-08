import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Long a=sc.nextLong(), b=sc.nextLong(), v=sc.nextLong();
        Long n1=(v-b)/(a-b), n2=(v-b)%(a-b);
        if(n2!=0) n1++;
        System.out.println(n1);
        
        sc.close();
    }
}