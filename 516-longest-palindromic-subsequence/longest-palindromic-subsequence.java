
class Solution {
    public int longestPalindromeSubseq(String s) {
        StringBuilder s2 = new StringBuilder(s);
        s2.reverse();

        int n = s.length();
        int[][] dp = new int[n][n];

        for(int[] ele : dp) Arrays.fill(ele, -1);

        return solve(s, s2.toString(), 0, 0, dp);
    }

    public int solve(String s, String t, int i, int j, int[][] dp) {
        if(i == s.length() || j == t.length()) return 0;

        if(dp[i][j] != -1) return dp[i][j];

        int ans = 0;

        if(s.charAt(i) == t.charAt(j)) {
            ans = 1 + solve(s, t, i + 1, j + 1, dp);
        } else {
            ans = Math.max(
                solve(s, t, i + 1, j, dp),
                solve(s, t, i, j + 1, dp)
            );
        }

        return dp[i][j] = ans;
    }
}
