public class Advanced18_LongestCommonSubsequence {
    static int length(String first, String second) {
        int[][] dp = new int[first.length() + 1][second.length() + 1];
        for (int row = 1; row <= first.length(); row++) {
            for (int column = 1; column <= second.length(); column++) {
                if (first.charAt(row - 1) == second.charAt(column - 1)) {
                    dp[row][column] = dp[row - 1][column - 1] + 1;
                } else {
                    dp[row][column] = Math.max(dp[row - 1][column], dp[row][column - 1]);
                }
            }
        }
        return dp[first.length()][second.length()];
    }

    public static void main(String[] args) {
        System.out.println("LCS length: " + length("ABCDGH", "AEDFHR"));
    }
}