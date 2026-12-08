import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        while(true) {
            String k=null;
            int[] n=new int[3];
            for(int i=0;i<3;i++) n[i]=sc.nextInt();
            if(n[0]==0&&n[1]==0&&n[2]==0) break;
            int max=0, no=0,h=0;
            for(int i=0;i<3;i++) if(n[i]>max) {
                max=n[i];
                no=i;
            }
            for(int i=0;i<3;i++) if(i!=no) h+=n[i];
            if(h<=max) {
                k="Invalid";
                System.out.println(k);
                continue;
            }
            if(n[0]==n[1]) {
                if(n[0]==n[2]) k="Equilateral";
                else k="Isosceles";
            }
            else {
                if(n[0]==n[2]||n[1]==n[2]) k="Isosceles";
                else k="Scalene";
            }
            System.out.println(k);
        }
        
        sc.close();
    }
}