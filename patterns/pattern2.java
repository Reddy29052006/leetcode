class StarTrianglePatternSolution {
    public void pattern2(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.printf("*");
            }
            System.out.println();
        }
    }
}

public class pattern2 {
    public static void main(String[] args) {
        StarTrianglePatternSolution s = new StarTrianglePatternSolution();
        s.pattern2(5);
    }
}