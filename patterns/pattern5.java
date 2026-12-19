class InvertedStarTrianglePatternSolution {
    public void pattern5(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("* ");
            }
            System.out.println();
        }
    }
}

public class pattern5 {
    public static void main(String[] args) {
        InvertedStarTrianglePatternSolution s = new InvertedStarTrianglePatternSolution();
        s.pattern5(5);
    }
}