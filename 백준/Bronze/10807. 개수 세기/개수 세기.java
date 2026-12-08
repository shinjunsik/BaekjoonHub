import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int no[]=new int[n];
        for(int i=0;i<n;i++) no[i]=sc.nextInt();
        int n1=sc.nextInt(),n2=0;
        for(int i=0;i<n;i++) {
            if(no[i]==n1) n2++;
        }
        System.out.println(n2);
        
        sc.close();
    }
}