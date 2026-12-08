import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int count=sc.nextInt();
        String[] st=new String[count];
        int n[]=new int[count];
        for(int i=0;i<count;i++) {
            st[i]=sc.next();
            n[i]=st[i].length();
        }
        for(int i=0;i<count;i++) {
            System.out.println(st[i].charAt(0)+""+st[i].charAt(n[i]-1));
        }
        
        sc.close();
    }
}