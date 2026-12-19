class AlternatingBinaryTrianglePatternSolution {
    public void pattern11(int n) {
        int state = 1;

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0)
                state = 0;
            else
                state = 1;

            for (int k = 1; k <= i; k++) {
                System.out.printf("%d ", state);
                state = 1 - state;
            }
            System.out.println();
        }
    }
}

public class pattern11 {
    public static void main(String[] args) {
        AlternatingBinaryTrianglePatternSolution s = new AlternatingBinaryTrianglePatternSolution();
        s.pattern11(5);
    }
}