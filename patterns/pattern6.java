class InvertedNumberTrianglePatternSolution {
    public void pattern6(int n) {
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("%d ", j);
            }
            System.out.println();
        }
    }
}

public class pattern6 {
    public static void main(String[] args) {
        InvertedNumberTrianglePatternSolution s = new InvertedNumberTrianglePatternSolution();
        s.pattern6(5);
    }
}