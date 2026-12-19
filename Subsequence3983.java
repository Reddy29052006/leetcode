class CanMakeSubsequenceSolution {
    public boolean canMakeSubsequence(String s, String t) {
        int a = 0, b = 0, n = s.length();
        for (char c : t.toCharArray()) {
            if (a < n && c == s.charAt(a))
                a++;
            a = Math.max(a, b + 1);
            if (b < n && c == s.charAt(b))
                b++;
            if (a == n)
                return true;
        }

        return false;
    }
}

public class Subsequence3983 {
    public static void main(String[] args) {

        CanMakeSubsequenceSolution solution = new CanMakeSubsequenceSolution();

        System.out.println(solution.canMakeSubsequence("cat", "chat"));
    }
}
