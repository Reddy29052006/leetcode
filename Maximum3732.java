
class LargestAbsoluteValuesProductSolution {
    public long maxProduct(int[] nums) {
        long first = 0;
        long second = 0;

        if (nums.length < 3) {
            return -1;
        }

        for (int i = 0; i < nums.length; i++) {
            if (Math.abs(nums[i]) > Math.abs(first)) {
                second = first;
                first = nums[i];
            } else if (Math.abs(nums[i]) > Math.abs(second))
                second = nums[i];
        }

        long p = first * second * (long) Math.pow(10, 5);

        if (p < 0)
            return -p;

        return p;
    }
}

public class Maximum3732 {
    public static void main(String[] args) {
        LargestAbsoluteValuesProductSolution solution = new LargestAbsoluteValuesProductSolution();

        int nums[] = { -100000, -100000, -100000 };
        solution.maxProduct(nums);
    }
}
