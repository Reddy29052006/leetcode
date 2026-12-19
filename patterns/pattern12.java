class SymmetricNumberPyramidPatternSolution {
    public void pattern12(int n) {
        for (int i = n; i >= 1; i--) {
            for (int k = 1; k <= n - i + 1; k++)
                System.out.printf("%d ", k);

            for (int j = 2; j <= i + (i - 1); j++)
                System.out.printf("  ");

            for (int k = n - i + 1; k >= 1; k--)
                System.out.printf("%d ", k);

            System.out.println();
        }
    }
}

public class pattern12 {
    public static void main(String[] args) {
        SymmetricNumberPyramidPatternSolution s = new SymmetricNumberPyramidPatternSolution();
        s.pattern12(5);
    }
}