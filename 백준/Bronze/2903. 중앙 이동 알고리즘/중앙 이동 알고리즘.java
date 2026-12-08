import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt(),s=2;
        for(int i=0;i<n;i++) {
            //한변의 점 개수 구하기
            int n1=1;
            for(int j=0;j<i;j++) {
                n1*=2;
            }
            s+=n1;
        }
        System.out.println(s*s);
        
        sc.close();
    }
}