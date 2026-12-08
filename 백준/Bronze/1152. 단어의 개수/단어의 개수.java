import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String t=s.trim();
        int n=1;
        if(t.length()==0) n=0;
        for(int i=0;i<t.length();i++) {
            if(t.charAt(i)==' ') n++;
        }
        System.out.println(n);
        
        sc.close();
    }
}