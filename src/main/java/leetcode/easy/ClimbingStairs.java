package main.java.leetcode.easy;

/**
 * Created by Siddendra on 23/05/2025.
 */
public class ClimbingStairs {

    public static int claimStairs(int n) {

        if(n ==1 ) return 1;

        int[] dp = new int[n + 1];
        dp[1] = 1;
        dp[2] = 2;

        for(int i=3; i<=n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }

        return dp[n];

    }

    public static void main(String[] args) {
        System.out.println(claimStairs(3));
    }


}
