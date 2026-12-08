import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int n=0;
        
        StringBuffer sb=new StringBuffer(s);
        String r=sb.reverse().toString();
        
        if(r.equals(s)) n=1;
        
        System.out.println(n);
        
        sc.close();
    }
}