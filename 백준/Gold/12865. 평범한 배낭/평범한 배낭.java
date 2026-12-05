import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int n  = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());

        int[] weights = new int[n+1];
        int[] values = new int[n+1];

        for(int i = 1; i <= n; i++){
            st = new StringTokenizer(br.readLine());
            int w =  Integer.parseInt(st.nextToken());
            int v =  Integer.parseInt(st.nextToken());

            weights[i] = w;
            values[i] = v;
        }

        int[][] dp = new int[n+1][k+1];

        for(int i= 1; i <= n; i++){
            int weight = weights[i];
            int value = values[i];
            for(int j = 1; j <=k; j++){
                if(j >= weight){
                    dp[i][j] = Integer.max(dp[i-1][j],dp[i-1][j-weight]+value);
                }else dp[i][j] = dp[i-1][j];
            }
        }

        System.out.print(dp[n][k]);

    }


}