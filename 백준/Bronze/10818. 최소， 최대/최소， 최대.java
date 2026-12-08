import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int no[]=new int[n];
        for(int i=0;i<n;i++) no[i]=sc.nextInt();
        int min=no[0], max=no[0];
        for(int i=1;i<n;i++) {
            if(no[i]<min) min=no[i];
            if(no[i]>max) max=no[i];
        }
        
        System.out.println(min+" "+max);
        
        sc.close();
    }
}