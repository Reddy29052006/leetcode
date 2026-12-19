import java.util.ArrayList;

public class ArrayPartition {

    public static void main(String[] args) {
        int[] nums = { 5, 2, 7, 8 };

        ArrayList<String> path = new ArrayList<>();

        partition(nums, 0, path);
    }

    static void partition(int[] nums, int start, ArrayList<String> path) {

        if (start == nums.length) {
            System.out.println(String.join(" ", path));
            return;
        }

        for (int end = start; end < nums.length; end++) {

            String subarray = getSubarray(nums, start, end);

            path.add(subarray);

            partition(nums, end + 1, path);

            path.remove(path.size() - 1);
        }
    }

    static String getSubarray(int[] nums, int start, int end) {
        String str = "[";

        for (int i = start; i <= end; i++) {
            str += nums[i];

            if (i < end) {
                str += ", ";
            }
        }

        str += "]";

        return str;
    }
}