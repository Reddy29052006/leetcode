class HourglassStarPatternSolution {
    public void pattern20(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = n; j >= i; j--)
                System.out.printf("* ");

            for (int j = 1; j <= (i - 1) * 2; j++)
                System.out.printf("  ");

            for (int j = n; j >= i; j--)
                System.out.printf("* ");

            System.out.println();
        }

        for (int i = 2; i <= n; i++) {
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

public class pattern20 {
    public static void main(String[] args) {
        HourglassStarPatternSolution s = new HourglassStarPatternSolution();
        s.pattern20(5);
    }
}