class Solution {
    public boolean canMakeSubsequence(String s, String t) {

        if (s.length() > t.length())
            return false;

        int i = 0;
        int count = 0;

        for (int k = 0; k < s.length(); k++) {
            char ch = s.charAt(k);
            int flag = 1;

            for (int j = i; j < t.length(); j++) {
                if (ch == t.charAt(j)) {
                    i = j + 1;
                    flag = 0;
                    break;
                }
            }

            if (flag == 1) {
                count++;
            }

            if (count > 1) {
                return false;
            }
        }

        if (count == 0) {
            return true;
        }

        return false;
    }
}

public class Subsequence3983 {
    public static void main(String[] args) {

        Solution solution = new Solution();

        System.out.println(solution.canMakeSubsequence("xs", "tusvu"));
    }
}
