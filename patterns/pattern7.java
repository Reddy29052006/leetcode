class StarPyramidPatternSolution {
    public void pattern7(int n) {
        for (int i = 1; i <= n; i++) {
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

public class pattern7 {
    public static void main(String[] args) {
        StarPyramidPatternSolution s = new StarPyramidPatternSolution();
        s.pattern7(5);
    }
}