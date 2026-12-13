class Solution {
    public void pattern13(int n) {
        int count = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("%d ", count);
                count++;
            }
            System.out.println();
        }
    }
}

public class pattern13 {
    public static void main(String[] args) {
        Solution s = new Solution();
        s.pattern13(5);
    }
}