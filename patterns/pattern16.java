class RepeatedRowAlphabetTrianglePatternSolution {
    public void pattern16(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                char ch = (char) ('A' + i - 1);
                System.out.printf("%c ", ch);
            }
            System.out.println();
        }
    }
}

public class pattern16 {
    public static void main(String[] args) {
        RepeatedRowAlphabetTrianglePatternSolution s = new RepeatedRowAlphabetTrianglePatternSolution();
        s.pattern16(5);
    }
}