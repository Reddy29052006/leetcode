class AlphabetHillPatternSolution {
    public void pattern17(int n) {
        for (int i = 1; i <= n; i++) {
            for (int k = 1; k <= n - i; k++) {
                System.out.printf("  ");
            }
            for (int j = 1; j <= i; j++) {
                char ch = (char) ('A' + j - 1);
                System.out.printf("%c ", ch);
            }
            for (int j = i; j >= 1; j--) {
                char ch = (char) ('A' + j - 1);
                System.out.printf("%c ", ch);
            }

            System.out.println();
        }
    }
}

public class pattern17 {
    public static void main(String[] args) {
        AlphabetHillPatternSolution s = new AlphabetHillPatternSolution();
        s.pattern17(5);
    }
}