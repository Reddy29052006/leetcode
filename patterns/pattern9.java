class DiamondStarPatternSolution {
    public void pattern9(int n) {
        for (int i = 1; i <= n; i++) {
            for (int k = n - i; k >= 0; k--) {
                System.out.printf("  ");
            }
            for (int j = 1; j <= i + (i - 1); j++) {
                System.out.printf("* ");
            }
            System.out.println();
        }

        for (int i = n; i >= 1; i--) {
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

public class pattern9 {
    public static void main(String[] args) {
        DiamondStarPatternSolution s = new DiamondStarPatternSolution();
        s.pattern9(5);
    }
}