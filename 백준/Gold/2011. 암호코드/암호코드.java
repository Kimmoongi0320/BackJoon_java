import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in)
        );
        String code = br.readLine();

        int[] dp = new int[code.length() + 1];

        dp[0] = 1;
        dp[1] = code.charAt(0) == '0' ? 0 : 1;

        for (int i = 2; i <= code.length(); i++) {
            int subNum = Integer.parseInt(code.substring(i - 2, i));

            if (code.charAt(i - 1) != '0') {
                dp[i] += dp[i - 1];
            }

            if (subNum >= 10 && subNum <= 26) {
                dp[i] += dp[i - 2];
            }

            dp[i] %= 1000000;
        }

        System.out.print(dp[code.length()]);
    }
}