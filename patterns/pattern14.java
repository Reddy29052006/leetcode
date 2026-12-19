class AlphabetTrianglePatternSolution {
    public void pattern14(int n) {
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                char ch = (char) ('A' + j - 1);
                System.out.printf("%c ", ch);
            }
            System.out.println();
        }
    }
}

public class pattern14 {
    public static void main(String[] args) {
        AlphabetTrianglePatternSolution s = new AlphabetTrianglePatternSolution();
        s.pattern14(5);
    }
}