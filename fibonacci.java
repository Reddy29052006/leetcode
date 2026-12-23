
public class fibonacci {

    static int climbStairs(int n) {
        int[] cost = { 10, 15, 20 };
        int dp[] = new int[cost.length + 1];
        dp[0] = 0;
        dp[1] = 0;

        for (int i = 2; i <=cost.length; i++) {
            dp[i] = Math.min(dp[i - 1] + cost[i - 1], dp[i - 2] + cost[i - 2]);
        }
        return dp[cost.length];

    }

    public static void main(String[] args) {
        int n = 5;

        int value = climbStairs(n);

        System.out.println(value);
    }

}
