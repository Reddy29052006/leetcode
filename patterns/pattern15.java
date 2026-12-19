class InvertedAlphabetTrianglePatternSolution {
    public void pattern15(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                char ch = (char) ('A' + j - 1);
                System.out.printf("%c ", ch);
            }
            System.out.println();
        }
    }
}

public class pattern15 {
    public static void main(String[] args) {
        InvertedAlphabetTrianglePatternSolution s = new InvertedAlphabetTrianglePatternSolution();
        s.pattern15(5);
    }
}