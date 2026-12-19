import java.util.*;

class ArrayChangeSolution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] op : operations) {
            int oldNum = op[0];
            int newNum = op[1];
            int index = map.get(oldNum);

            map.remove(oldNum);
            map.put(newNum, index);
        }

        for (int key : map.keySet()) {
            nums[map.get(key)] = key;
        }

        return nums;
    }
}

public class leetCode2295 {

    public static void main(String[] args) {
        int nums[] = { 1, 2, 4, 6 };
        int operations[][] = { { 1, 3 }, { 4, 7 }, { 6, 1 } };

        ArrayChangeSolution sol = new ArrayChangeSolution();
        nums = sol.arrayChange(nums.clone(), operations.clone());

        for (int i = 0; i < nums.length; i++) {
            System.out.print(" " + nums[i]);
        }
    }
}