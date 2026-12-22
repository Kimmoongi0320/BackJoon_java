import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        while(true){
            StringTokenizer st = new StringTokenizer(br.readLine());

            int n = Integer.parseInt(st.nextToken());
            double m =  Double.parseDouble(st.nextToken());

            if(n == 0) return ;

            int[] dp = new int[(int)Math.round(m*100)+1];
            int[] calories = new int[n];
            int[] prices = new int[n];

            for(int i = 0; i < n; i++){
                st = new StringTokenizer(br.readLine());
                calories[i] = Integer.parseInt(st.nextToken());
                double price = Double.parseDouble(st.nextToken());
                prices[i] = (int)Math.round(price*100);
            }

            for(int i = 1; i < (int)Math.round(m*100)+1; i++){
                for(int j = 0; j < n; j++){
                    int price = prices[j];
                    int calory =  calories[j];

                    if(price > i) continue;

                    dp[i] = Math.max(dp[i],dp[i-price]+calory);
                }
            }
            System.out.println(dp[(int)Math.round(m*100)]);

        }
    }
}