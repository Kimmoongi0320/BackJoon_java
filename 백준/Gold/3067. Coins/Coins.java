import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine());

        while(t-- > 0){
            int n = Integer.parseInt(br.readLine());
            int[] coins = new int[n];

            StringTokenizer st = new StringTokenizer(br.readLine());
            for(int i = 0; i < n; i++){
                int coin = Integer.parseInt(st.nextToken());
                coins[i] = coin;
            }

            int money = Integer.parseInt(br.readLine());
            int[] dp = new int[money + 1];

            dp[0] = 1;
            for (int coin : coins) {
                for (int i = coin; i <= money; i++) {
                    dp[i] += dp[i - coin];
                }
            }

            System.out.println(dp[money]);
        }
    }
}