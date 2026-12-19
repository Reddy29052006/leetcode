class InvertedStarPyramidPatternSolution {
    public void pattern8(int n) {
        for (int i = n; i >=1; i--) {
            for (int k = n - i; k >= 0; k--) {
                System.out.printf("  ");
            }
            for (int j = 1; j <= i + (i - 1); j++) {
                System.out.printf("* ");
            }
            System.out.println();
        }
    }
}

public class pattern8 {
    public static void main(String[] args) {
        InvertedStarPyramidPatternSolution s = new InvertedStarPyramidPatternSolution();
        s.pattern8(5);
    }
}