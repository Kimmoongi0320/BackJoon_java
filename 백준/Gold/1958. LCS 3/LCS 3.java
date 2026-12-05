import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        String first = br.readLine();
        String second = br.readLine();
        String third = br.readLine();

        System.out.println(lcs(first, second, third));
    }

    public static int lcs(String a, String b, String c) {
        int alen = a.length();
        int blen = b.length();
        int clen = c.length();

        int[][][] dp = new int[alen+1][blen+1][clen+1];

        for (int i = 1; i <= alen; i++) {
            for (int j = 1; j <= blen; j++) {
                for (int k = 1; k <= clen; k++) {

                    if (a.charAt(i-1) == b.charAt(j-1)
                        && b.charAt(j-1) == c.charAt(k-1)) {

                        dp[i][j][k] = dp[i-1][j-1][k-1] + 1;

                    } else {

                        dp[i][j][k] = Math.max(
                            dp[i-1][j][k],
                            Math.max(
                                dp[i][j-1][k],
                                dp[i][j][k-1]
                            )
                        );
                    }
                }
            }
        }

        return dp[alen][blen][clen];
    }
}