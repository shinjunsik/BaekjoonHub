import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(),c=0;
        int[] no=new int[n];
        for(int i=0;i<n;i++) no[i]=sc.nextInt();
        for(int i=0;i<n;i++) {
            for(int j=2;j<no[i];j++) if(no[i]%j==0) {
                c--;
                break;
            }
            if(no[i]>=2) c++;
        }
        System.out.println(c);
        
        sc.close();
    }
}