class AlphabetIncreasingTrianglePatternSolution {
    public void pattern18(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = n; j >= i; j--) {
                char ch = (char) ('A' + j - 1);
                System.out.printf("%c ", ch);
            }

            System.out.println();
        }
    }
}

public class pattern18 {
    public static void main(String[] args) {
        AlphabetIncreasingTrianglePatternSolution s = new AlphabetIncreasingTrianglePatternSolution();
        s.pattern18(5);
    }
}