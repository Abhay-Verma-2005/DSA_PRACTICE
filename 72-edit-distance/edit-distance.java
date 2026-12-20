class Solution {
    public int minDistance(String word1, String word2) {
        int[][] dp = new int[word1.length()][word2.length()];
        for(int[] ele: dp) Arrays.fill(ele,-1);
        return solve(word1, word2, 0,0,dp);
    }
    public int solve(String s, String t, int i, int j, int[][] dp){
        if(i>=s.length() && j>=t.length()) return 0;
        if(i==s.length()) return t.length()-j;
        if(j==t.length()) return s.length()-i;
        if(s.charAt(i)==t.charAt(j)){
            return solve(s,t,i+1,j+1, dp);
        }
        if(dp[i][j]!=-1)return dp[i][j];
        // delete
        int a= 1+solve(s,t,i+1,j,dp);
        // insert
        int b= 1+solve(s,t,i,j+1,dp);
        // replace
        int c= 1+solve(s,t,i+1,j+1,dp);
        return dp[i][j]=Math.min(a,Math.min(b,c));
    }
}