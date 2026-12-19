class IncreasingDecreasingStarTrianglePatternSolution {
    public void pattern10(int n) {
        for (int i = 1; i <= n; i++) {
            for (int k = 1; k <= i; k++) {
                System.out.printf("*  ");
            }
            System.out.println();
        }

        for (int i = 1; i <= n; i++) {
            for (int k = 1; k <= n - i; k++) {
                System.out.printf("*  ");
            }
            System.out.println();
        }
    }
}

public class pattern10 {
    public static void main(String[] args) {
        IncreasingDecreasingStarTrianglePatternSolution s = new IncreasingDecreasingStarTrianglePatternSolution();
        s.pattern10(5);
    }
}