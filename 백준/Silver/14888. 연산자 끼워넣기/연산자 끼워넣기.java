import java.io.*;

// 백준 14888번: 연산자 끼워넣기
public class Main {
    static int maxResult = Integer.MIN_VALUE;
    static int minResult = Integer.MAX_VALUE;
    static int[] numArr;
    static int[] opArr;

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String input1 =  reader.readLine();
        String input2 =  reader.readLine();
        String input3 =  reader.readLine();

        // 수의 개수
        int count= Integer.parseInt(input1);
        // 수 배열
        String[] i2Arr = input2.split(" ");
        // 연산자 개수 배열 (+,-,*,/)
        String[] i3Arr = input3.split(" ");

        // 정수 배열로 변환
        numArr = new int[i2Arr.length];
        // 연산자 개수 배열
        opArr = new int[4];

        // 배열 값 넣기
        for(int i=0; i<i2Arr.length; i++){
            numArr[i] = Integer.parseInt(i2Arr[i]);
        }

        // 연산자 개수 배열 값 넣기
        for(int i=0;i<opArr.length;i++){
            opArr[i] = Integer.parseInt(i3Arr[i]);
        }

        // DFS 탐색
        dfs(count,1,numArr[0]);

        // 결과 출력
        writer.write(String.valueOf(maxResult));
        writer.newLine();
        writer.write(String.valueOf(minResult));
        writer.newLine();
        writer.flush();

        // 스트림 닫기
        writer.close();
        reader.close();
    }

    static void dfs(int N, int depth, int currentValue) {
        // 종료 조건
        if(depth==N) {
            if(currentValue> maxResult) {
                maxResult= currentValue;
            }
            if(currentValue<minResult) {
                minResult= currentValue;
            }
            return;
        }

        // 연산자 개수만큼 반복
        for(int i=0;i<4;i++) {
            if(opArr[i]<=0) continue;

            opArr[i]--;

            int nextValue =calculate(currentValue, numArr[depth], i);
            dfs(N, depth+1, nextValue);

            opArr[i]++;
        }
    }

    static int calculate(int a, int b, int op) {
        return switch (op) {
            case 0 -> a + b;
            case 1 -> a - b;
            case 2 -> a * b;
            case 3 -> a / b;
            default -> 0;
        };
    }
}
