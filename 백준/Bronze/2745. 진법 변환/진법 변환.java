import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int n=sc.nextInt(),sum=0,n1=s.length();
        for(int i=0;i<s.length();i++) {
            char c=s.charAt(i);
            int num, n2=1;
            if((int)c>=65) num=(int)c-55;
            else num=(int)c-'0';
            for(int j=1;j<(n1-i);j++) n2*=n;
            sum+=num*n2;
        }
        
        System.out.println(sum);
        
        sc.close();
    }
}