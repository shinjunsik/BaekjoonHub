import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int n1=scanner.nextInt(), n2=scanner.nextInt(), n3=scanner.nextInt(), grade=0,m=0, b=0;
        
        if(n1==n2) grade++;
        if(n2==n3) grade++;
        if(n1==n3) grade++;
        
        b=(n1>n2) ? n1 : n2;
        b=(b>n3) ? b : n3;
        
        switch(grade) {
            case 3:
                m=10000+n1*1000;
                break;
            case 1:
                if(n1==n2) m=1000+n1*100;
                else m=1000+n3*100;
                break;
            default:
                m=b*100;
        }
        
        System.out.println(m);
            
        scanner.close();
    }
}