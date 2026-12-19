class ButterflyStarPatternSolution {
    public void pattern19(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = n; j >= i; j--)
                System.out.printf("* ");

            for (int j = 1; j <= (i - 1) * 2; j++)
                System.out.printf("  ");

            for (int j = n; j >= i; j--)
                System.out.printf("* ");

            System.out.println();
        }

        for (int i = n; i >= 1; i--) {
            for (int j = n; j >= i; j--)
                System.out.printf("* ");

            for (int j = 1; j <= (i - 1) * 2; j++)
                System.out.printf("  ");

            for (int j = n; j >= i; j--)
                System.out.printf("* ");

            System.out.println();
        }
    }
}

public class pattern19 {
    public static void main(String[] args) {
        ButterflyStarPatternSolution s = new ButterflyStarPatternSolution();
        s.pattern19(5);
    }
}