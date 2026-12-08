import java.util.Scanner;

class Main {
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int n=0;
        for(int i=0;i<s.length();i++) {
            if(i>=1) {
                if(s.charAt(i)=='=') {
                if(i>=2) {
                    if(s.charAt(i-1)=='z'&&s.charAt(i-2)=='d') n--;
                }
                if(s.charAt(i-1)=='s'||s.charAt(i-1)=='z'||s.charAt(i-1)=='c') continue;
            }
            if(s.charAt(i)=='-') {
                if(s.charAt(i-1)=='c'||s.charAt(i-1)=='d') continue;
            }
            if(s.charAt(i)=='j') {
                if(s.charAt(i-1)=='l'||s.charAt(i-1)=='n') continue;
            }
            }
            n++;
        }
        System.out.println(n);
        
        sc.close();
    }
}
