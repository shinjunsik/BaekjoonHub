import java.util.Scanner;

class Main {
    public static float t(String g) {
        float n;
        switch(g) {
            case "A+":
                n=4.5f;
                break;
            case "A0":
                n=4.0f;
                break;
            case "B+":
                n=3.5f;
                break;
            case "B0":
                n=3.0f;
                break;
            case "C+":
                n=2.5f;
                break;
            case "C0":
                n=2.0f;
                break;
            case "D+":
                n=1.5f;
                break;
            case "D0":
                n=1.0f;
                break;
            case "F":
                n=0.0f;
                break;
            default :
                n=-1f;
                break;
        }
        return n;
    }
    
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String[] st=new String[20], grade=new String[20];
        float[] credit=new float[20];
        float score=0,n=0;
        for(int i=0;i<20;i++) {
            st[i]=sc.next();
            credit[i]=sc.nextFloat();
            grade[i]=sc.next();
        }
        for(int i=0;i<20;i++) {
            if(t(grade[i])!=-1) {
                score+=t(grade[i])*credit[i];
                n+=credit[i];
            }
        }
        
        System.out.println(score/n);
    }
}