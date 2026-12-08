import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String a=sc.next();
        for(int i=97;i<=122;i++) {
            int n=-1;
            for(int j=0;j<a.length();j++) {
                if(((int)a.charAt(j))==i) {
                    n=j;
                    break;
                }
            }
            System.out.print(n+" ");
        }
        
        sc.close();
    }
}