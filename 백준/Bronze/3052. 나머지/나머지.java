import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1=0, n[]=new int[10];
        for(int i=0;i<10;i++) n[i]=sc.nextInt()%42;
        for(int i=0;i<10;i++) {
            int n2=0;
            for(int j=i+1;j<10;j++) {
                if(n[i]==-1) break;
                if(n[i]!=n[j]) n2=1;
                if(n[i]==n[j]) n[j]=-1;
            }
            if(n2==1) n1++;
        }
        if(n[9]!=-1||n1==0) n1++;
        System.out.println(n1);
        
        sc.close();
    }
}