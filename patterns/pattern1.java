class SolidSquarePatternSolution {
  public void pattern1(int n) {
    for (int i = 1; i <= n; i++) {
      for (int j = 1; j <= n; j++) {
        System.out.printf("*");
      }
      System.out.println();
    }
  }
}

public class pattern1 {
  public static void main(String[] args) {
    SolidSquarePatternSolution s = new SolidSquarePatternSolution();
    s.pattern1(5);
  }
}