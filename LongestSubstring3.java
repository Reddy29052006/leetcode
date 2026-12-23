import java.util.*;

class LongestSubstringSolution {
    public int lengthOfLongestSubstring(String s) {
        if (s.isEmpty())
            return 0;

        int left = 0;
        int max = 1;

        HashSet<Character> set = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {

            char c = s.charAt(right);

            while (set.contains(c)) {
                set.remove(s.charAt(left));
                left++;
            }

            set.add(c);

            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}

public class LongestSubstring3 {
    public static void main(String[] args) {
        String s = "abcabcbb";

        LongestSubstringSolution sol = new LongestSubstringSolution();
        int count = sol.lengthOfLongestSubstring(s);

        System.out.println(count);
    }
}