import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String[] s=new String[100];
        int i=0;
        while(true) {
            int n1=sc.nextInt(), n2=sc.nextInt();
            if(n1==0&&n2==0) break;
            if(n1%n2==0&&n1!=n2) s[i++]="multiple";
            else if(n2%n1==0&&n1!=n2) s[i++]="factor";
            else s[i++]="neither";
        }
        for(int j=0;j<i;j++) System.out.println(s[j]);
        
        sc.close();
    }
}