import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int x=sc.nextInt(),n=0,i=1;
        while(true) {
            //분모, 분자합 구하기
            n+=i;
            if(x<=n) {
                n-=(i++);
                break;
            }
            i++;
        }
        //몇번째 숫자인지 구하기
        x-=n;
        if(i%2==0) System.out.println((i-x)+"/"+x);
        else System.out.println(x+"/"+(i-x));
        
        sc.close();
    }
}