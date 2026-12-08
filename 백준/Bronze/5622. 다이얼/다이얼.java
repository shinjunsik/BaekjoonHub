import java.util.Scanner;

class Main {
    
    public static int no(char c) {
        int n=1;
        switch(c) {
            case 'A':
            case 'B':
            case 'C':
                n=2;
                break;
            case 'D':
            case 'E':
            case 'F':
                n=3;
                break;
            case 'G':
            case 'H':
            case 'I':
                n=4;
                break;
            case 'J':
            case 'K':
            case 'L':
                n=5;
                break;
            case 'M':
            case 'N':
            case 'O':
                n=6;
                break;
            case 'P':
            case 'Q':
            case 'R':
            case 'S':
                n=7;
                break;
            case 'T':
            case 'U':
            case 'V':
                n=8;
                break;
            default:
                n=9;
                break;
        }
        return n;
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String a=sc.next();
        int sum=0;
        for(int i=0;i<a.length();i++) {
            sum+=no(a.charAt(i));
        }
        sum+=a.length();
        System.out.println(sum);
        
        sc.close();
    }
}
