class ConcentricNumberPatternSolution {
    public void pattern22(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = n; j >= 1; j--) {
                if (j >= i)
                    System.out.printf("%d ", j);
                else
                    System.out.printf("%d ", i);
            }
            for (int j = 2; j <= n; j++) {
                if (j >= i)
                    System.out.printf("%d ", j);
                else
                    System.out.printf("%d ", i);
            }
            System.out.println();
        }

        for (int i = 2; i <= n; i++) {
            for (int j = n; j >= 1; j--) {
                if (j >= i)
                    System.out.printf("%d ", j);
                else
                    System.out.printf("%d ", i);
            }
            for (int j = 2; j <= n; j++) {
                if (j >= i)
                    System.out.printf("%d ", j);
                else
                    System.out.printf("%d ", i);
            }
            System.out.println();
        }
    }
}

public class pattern22 {
    public static void main(String[] args) {
        ConcentricNumberPatternSolution s = new ConcentricNumberPatternSolution();
        s.pattern22(5);
    }
}