class RepeatedRowNumberTrianglePatternSolution {
    public void pattern4(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("%d", i);
            }
            System.out.println();
        }
    }
}

public class pattern4 {
    public static void main(String[] args) {
        RepeatedRowNumberTrianglePatternSolution s = new RepeatedRowNumberTrianglePatternSolution();
        s.pattern4(5);
    }
}