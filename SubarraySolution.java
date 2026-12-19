public class SubarraySolution {
    public static void main(String[] args) {
        int nums[] = { 5, 2, 7 };

        recursion(nums, 0, 1);
    }

    public static void partions(int nums[], int i, int partition) {
        if (i + partition > nums.length)
            return;

        display(nums, i, partition);
        partions(nums, i + 1, partition);

    }

    public static void recursion(int nums[], int i, int partition) {
        if (i >= nums.length)
            return;

        partions(nums, 0, partition);
        recursion(nums, i + 1, partition + 1);
    }

    static void display(int nums[], int j, int partition) {

        System.out.printf("[");

        for (int i = j; i < j + partition; i++) {
            System.out.printf("%d ", nums[i]);
        }

        System.out.printf("], ");
    }
}