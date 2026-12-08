import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n1[]=new int[6];
        int n2[]={1,1,2,2,2,8};
        
        for(int i=0;i<6;i++) n1[i]=sc.nextInt();
        for(int i=0;i<6;i++) System.out.print((n2[i]-n1[i])+" ");
        
        sc.close();   
    }
}