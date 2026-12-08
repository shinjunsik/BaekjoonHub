import java.io.*;
import java.util.ArrayList;

// 백준 14889번: 스타트와 링크
public class Main {
    static int length;
    static int[][] ability;
    static ArrayList<Integer> teamA=new ArrayList<>();
    static int minDifference=Integer.MAX_VALUE;

    public static void main(String[] args) throws IOException {
        BufferedReader reader=new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer=new BufferedWriter(new OutputStreamWriter(System.out));

        String input;
        // 능력치 입력
        input= reader.readLine();
        length=Integer.parseInt(input);

        // 능력치 2차원 배열 초기화
        ability=new int[length][length];

        // 능력치 입력 및 파싱
        for(int i=0;i<length;i++) {
            input=reader.readLine();
            parse(i, input);
        }

        dfs(length/2, 0);

        writer.write(String.valueOf(minDifference));
        writer.newLine();
        writer.flush();

        writer.close();
        reader.close();
    }

    // 능력치 파싱 -> 2차원 배열에 저장
    static void parse(int count,String input) {
        String[] arr=input.split(" ");

        for(int i=0;i<length;i++) {
            ability[count][i]=Integer.parseInt(arr[i]);
        }
    }

    static void dfs(int N, int depth) {
        if(depth==N) {
            int difference=abilityDifference();

            if(difference<minDifference) {
                minDifference=difference;
            }
            return;
        }

        for(int i=0;i<length;i++) {
            if(teamA.size()>=length/2) {
                continue;
            }

            if(!teamA.isEmpty()) {
                if(i<=teamA.get(teamA.size()-1)) {
                    continue;
                }
            }

            teamA.add(i);

            dfs(N, depth+1);

            teamA.remove(teamA.size()-1);
        }
    }

    // 능력치 차이 계산
    static int abilityDifference() {
        ArrayList<Integer> teamB=new ArrayList<>();

        for(int i=0;i<length;i++) {
            if(!teamA.contains(i)) {
                teamB.add(i);
            }
        }

        int result= calculateAbility(teamA) - calculateAbility(teamB);

        return result>0? result: -result;
    }

    // 팀 능력치 계산
    static int calculateAbility(ArrayList<Integer> team) {
        int sum=0;

        for(int i: team) {
            for(int j: team) {
                if(i==j) {
                    continue;
                }

                sum+=ability[i][j];
            }
        }

        return sum;
    }
}
