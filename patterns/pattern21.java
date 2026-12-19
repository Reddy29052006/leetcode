class HollowSquarePatternSolution {
    public void pattern21(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}

public class pattern21 {
    public static void main(String[] args) {
        HollowSquarePatternSolution s = new HollowSquarePatternSolution();
        s.pattern21(5);
    }
}