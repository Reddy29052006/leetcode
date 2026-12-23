public class ArrayPartition {
    static int prenNumsSum[];
    static int preCostSum[];

    static long minCost;

    public static void main(String[] args) {
        int[] nums = { 3, 1, 4 };
        int[] cost = { 4, 6, 6 };
        int k = 1;
        int len = nums.length;

        prenNumsSum = new int[len + 1];
        preCostSum = new int[len + 1];

        preCostSum[0] = prenNumsSum[0] = 0;
        for (int i = 0; i < nums.length; i++) {
            prenNumsSum[i + 1] = prenNumsSum[i] + nums[i];
            preCostSum[i + 1] = preCostSum[i] + cost[i];
        }

        minCost = preCostSum[len] * (prenNumsSum[len] + (long) k);

        partition(nums, 0, k, 0L, 1L);

        System.out.println(minCost);
    }

    static void partition(int[] nums, int start, int k, long totalSum, long count) {

        if (start == nums.length) {

            if (totalSum < minCost)
                minCost = totalSum;
            return;
        }

        for (int end = start; end < nums.length; end++) {

            long sum = prenNumsSum[end + 1] + (count * k);
            sum *= preCostSum[end + 1] - preCostSum[start];

            partition(nums, end + 1, k, totalSum + sum, count + 1);

        }
    }
}