import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(br.readLine());
        int[] first = new int[n];
        int[] second = new int[n];

        StringTokenizer st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            first[i] = Integer.parseInt(st.nextToken());
        }

        st = new StringTokenizer(br.readLine());
        for(int i = 0; i < n; i++){
            second[i] = Integer.parseInt(st.nextToken());
        }

        int[][] dp = new int[n][n];
        for(int i = 0; i < n; i++){
            Arrays.fill(dp[i], Integer.MIN_VALUE);
        }
        for(int i = 0; i < n; i++){
            dp[i][i] = first[i] * second[i];
        }
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len - 1 < n; i++) {
                int j = i + len - 1;

                dp[i][j] = first[i] * second[j]
                        + first[j] * second[i];

                if (len > 2) {
                    dp[i][j] += dp[i + 1][j - 1];
                }
            }
        }
        int max = Integer.MIN_VALUE;
        int b = 0;
        int e = 0;

        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                if (max < dp[i][j]) {
                    max = dp[i][j];
                    b = i;
                    e = n - 1 - j;
                }
            }
        }

        System.out.println(b + " " + e);
        System.out.println(max);


    }
}