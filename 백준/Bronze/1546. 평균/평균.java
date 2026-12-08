import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        float s[]=new float[n],sum=0,b=0;
        for(int i=0;i<n;i++) s[i]=sc.nextInt();
        for(int i=0;i<s.length;i++) if(s[i]>b) b=s[i];
        for(int i=0;i<s.length;i++) {
            s[i]=s[i]/b*100;
            sum+=s[i];
        }
        
        System.out.println((sum/n));
        
        sc.close();
    }
}