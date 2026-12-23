class subArrayRangesSolution {
    public long subArrayRanges(int[] nums) {
        long sum = 0;
        for (int j = 0; j < nums.length; j++) {
            long max = nums[j];
            long min = nums[j];
            for (int k = j + 1; k < nums.length; k++) {
                if (min > nums[k])
                    min = nums[k];

                if (max < nums[k])
                    max = nums[k];
                sum += max - min;
            }
        }
        return sum;
    }
}

public class subArrayRangeSum2104 {
    public static void main(String[] args) {
        int[] nums = new int[] { 1, 2, 3 };
        subArrayRangesSolution sol = new subArrayRangesSolution();
        long sum = sol.subArrayRanges(nums);
        System.out.println(sum);
    }
}
