import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        Long n=sc.nextLong(), b=sc.nextLong();
        int i=0;
        Long n1=1L;
        while(n>=n1) {
            //자릿수 구하기
            n1*=b;
            i++;
        }
        n1/=b;
        
        for(int j=0;j<i;j++) {
            //첫째 자릿수 부터 차례대로 출력
            Long n2=n/n1;
            if(n2>=10) System.out.print((char)(n2+55));
            else System.out.print(n2);
            n%=n1;
            n1/=b;
        }
        
        sc.close();
    }
}