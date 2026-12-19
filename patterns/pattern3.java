class AscendingNumberTrianglePatternSolution {
    public void pattern3(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("%d", j);
            }
            System.out.println();
        }
    }
}

public class pattern3 {
    public static void main(String[] args) {
        AscendingNumberTrianglePatternSolution s = new AscendingNumberTrianglePatternSolution();
        s.pattern3(5);
    }
}