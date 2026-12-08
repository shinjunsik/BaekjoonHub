import java.io.*;
import java.util.HashMap;

// 백준 9184번: 신나는 함수 실행
public class Main {
    static HashMap<Pair, Integer> memo = new HashMap<>();
    private static final BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    private static final BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
    static String input;

    // Pair 레코드 정의 -> Java 16 이상에서 사용 가능
//    protected record Pair(int x, int y, int z) {}

    // Pair 클래스 정의 -> 레코드 사용 불가 시 대체용
    protected static class Pair {
        int x, y, z;

        // 생성자
        public Pair(int x, int y, int z) {
            this.x = x;
            this.y = y;
            this.z = z;
        }

        // toString 메서드 오버라이드
        @Override
        public String toString() {
            return x+" "+y+" "+z;
        }

        // equals 및 hashCode 메서드 오버라이드
        @Override
        public boolean equals(Object o) {
            if(!(o instanceof Pair)) {
                return false;
            }
            Pair other = (Pair) o;
            return this.x==other.x && this.y==other.y && this.z==other.z;
        }

        @Override
        public int hashCode() {
            return (x+","+y+","+z).hashCode();
        }
    }

    // 메인 메서드
    public static void main(String[] args) throws IOException {
        // 입력 및 출력 처리
        while(true) {
            // 입력 받기
            input=reader.readLine();
            Pair pair= parse();

            // 종료 조건
            if(pair.x==-1 && pair.y==-1 && pair.z==-1) {
                break;
            }

            // 결과 계산 및 출력
            Integer result = rcs(pair);
            writer.write(String.format("w(%d, %d, %d) = %d", pair.x, pair.y, pair.z, result));
            writer.newLine();
            writer.flush();
        }
    }

    // 입력 파싱
    static Pair parse() {
        String[] arr = input.split(" ");
        return new Pair(Integer.parseInt(arr[0]), Integer.parseInt(arr[1]), Integer.parseInt(arr[2]));
    }

    // 재귀 함수 w(x, y, z)
    static Integer rcs(Pair pair) {
        if(memo.containsKey(pair)) {
            return memo.get(pair);
        }

        if(pair.x<=0 || pair.y<=0 || pair.z<=0) {
            return 1;
        }
        else if(pair.x>20 || pair.y>20 || pair.z>20) {
            return rcs(new Pair(20, 20, 20));
        }
        else if(pair.x<pair.y && pair.y<pair.z) {
            int result = rcs(new Pair(pair.x, pair.y, pair.z-1))
                    + rcs(new Pair(pair.x,pair.y-1,pair.z-1))
                    - rcs(new Pair(pair.x, pair.y-1,pair.z));
            memo.put(pair, result);
            return result;
        }
        else {
            int result = rcs(new Pair(pair.x-1,pair.y,pair.z))
                    + rcs(new Pair(pair.x-1,pair.y-1,pair.z))
                    + rcs(new Pair(pair.x-1,pair.y,pair.z-1))
                    - rcs(new Pair(pair.x-1,pair.y-1,pair.z-1));
            memo.put(pair, result);
            return result;
        }
    }
}
