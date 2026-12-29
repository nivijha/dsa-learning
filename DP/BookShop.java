import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BookShop {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int x = Integer.parseInt(st.nextToken());

        int[] prices = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            prices[i] = Integer.parseInt(st.nextToken());
        }

        int[] pages = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            pages[i] = Integer.parseInt(st.nextToken());
        }

        // dp[i][j]: maximum pages achievable using the first i books (1-based, i=0 means no books) with total cost at most j (j=0..x)
        int[][] dp = new int[n + 1][x + 1];

        // No need to explicitly initialize dp[i][j] to 0, as Java does this by default.

        for (int i = 1; i <= n; i++) {
            int price = prices[i - 1];
            int page = pages[i - 1];
            for (int j = 0; j <= x; j++) {
                if (j >= price) {
                    dp[i][j] = Math.max(dp[i-1][j], dp[i - 1][j - price] + page);
                } else {
                    dp[i][j] = dp[i - 1][j];
                }
            }
        }

        System.out.println(dp[n][x]);
    }
}
