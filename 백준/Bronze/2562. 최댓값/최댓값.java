import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n[]=new int[9], max=0,n1=0;
        for(int i=0;i<9;i++) n[i]=sc.nextInt();
        for(int i=0;i<9;i++) {
            if(n[i]>max) {
                max=n[i];
                n1=i+1;
            }
        }
        System.out.println(max+"\n"+n1);
        
        sc.close();
    }
}