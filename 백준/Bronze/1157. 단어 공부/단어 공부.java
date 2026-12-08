import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.next();
        int n[]=new int[26],n1=-2,max=-1;
        for(int i=0;i<s.length();i++) {
            int n2=(int)s.charAt(i);
            if(n2>=65 &&n2<=90) n[n2-65]++;
            else n[n2-97]++;
        }
        for(int i=0;i<26;i++) {
            if(n[i]>max) {
                max=n[i];
                n1=i;
            }
            else if(n[i]==max) {
                if(max==0) continue;
                else {
                    n1=-2;
                }
            }
        }
        System.out.println((char)(n1+65));
        
        sc.close();
    }
}