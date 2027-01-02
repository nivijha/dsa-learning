
class Solution {

    public int findMaxForm(String[] strs, int m, int n) {

        int[][] dp = new int[m + 1][n + 1];

        for(int i = 0; i < strs.length; i++) {

            int zeroes = 0;
            int ones = 0;

            for(int j = 0; j < strs[i].length(); j++) {
                if(strs[i].charAt(j) == '0') {
                    zeroes++;
                } else {
                    ones++;
                }
            }

            for(int k = m; k >= zeroes; k--) {

                for(int l = n; l >= ones; l--) {

                    dp[k][l] = Math.max(dp[k][l], 1 + dp[k - zeroes][l - ones]);
                }
            }
        }

        return dp[m][n];
    }
}
