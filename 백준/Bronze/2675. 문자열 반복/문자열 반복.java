import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int t=sc.nextInt();
        int n[]=new int[t];
        String s[]=new String[t];
        for(int i=0;i<t;i++) {
            n[i]=sc.nextInt();
            s[i]=sc.next();
        }
        for(int i=0;i<t;i++) {
            for(int j=0;j<s[i].length();j++) {
                for(int k=0;k<n[i];k++) {
                    System.out.print(s[i].charAt(j));
                }
            }
            System.out.println();
        }
        
        sc.close();
    }
}