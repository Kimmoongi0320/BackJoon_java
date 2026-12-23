import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String line;

        while((line = br.readLine()) != null){
            StringTokenizer st = new StringTokenizer(line);
            String str1 = st.nextToken();
            String str2 = st.nextToken();


            int[][]dp = new int[str1.length()+1][str2.length()+1];


            for(int i= 1; i <= str1.length(); i++){
                for(int j = 1; j <= str2.length(); j++){
                    if(str1.charAt(i-1) == str2.charAt(j-1)){
                        dp[i][j] = dp[i-1][j-1] + 1;
                    }else{
                        dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                    }
                }
            }

            List<int[]> pos = new ArrayList<>();
            int curX = str1.length();
            int curY = str2.length();

            while(dp[curX][curY] > 0){
                int cur = dp[curX][curY];
                if(dp[curX-1][curY] == cur){
                    curX =  curX-1;
                    continue;
                }else if(dp[curX][curY-1] == cur){
                    curY = curY-1;
                    continue;
                }

                pos.add(new int[]{curX-1,curY-1});
                curX--;
                curY--;
            }

            String answer = "";
            int start1 = 0;
            int start2 = 0;
            for(int i = pos.size() - 1; i >= 0; i--){
                int[] cur =  pos.get(i);
                int x =  cur[0];
                int y = cur[1];

                for(int j = start1; j < x; j++){
                    answer += str1.charAt(j);
                    start1++;
                }
                for(int j = start2; j < y; j++){
                    answer += str2.charAt(j);
                    start2++;
                }
                answer += str1.charAt(x);
                start1++;
                start2++;
            }
            for(int i = start1; i < str1.length(); i++){
                answer += str1.charAt(i);
            }
            for(int i = start2; i < str2.length(); i++){
                answer += str2.charAt(i);
            }

            System.out.println(answer);

        }

    }
}