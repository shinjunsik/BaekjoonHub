import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(), n3=0;
        for(int i=0;i<n;i++) {
            String s=sc.next();
            int n1[]=new int[26], n2=0;
            n1[s.charAt(0)-97]++;
            for(int j=1;j<s.length();j++) {
                if(s.charAt(j-1)==(s.charAt(j))) continue;
                n1[s.charAt(j)-97]++;
                if(n1[s.charAt(j)-97]>1) n2=1;
            }
            if(n2==0) n3++;
        }
        System.out.println(n3);
        
        sc.close();
    }
}