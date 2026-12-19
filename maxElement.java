class RecursiveMaximumElementSolution {
    int count = 0;

    int maxElement(int a[], int n) {
        count++;
        if (n == 1) {
            count++;
            return a[0];
        }

        count++;
        int temp = maxElement(a, n - 1);

        count++;
        if (temp > a[n - 1]) {
            count++;
            return temp;
        }

        count++;
        return a[n - 1];
    }
}

public class maxElement {
    public static void main(String[] args) {
        int ar[] = { 4, 1, 52, 61, 4 };
        RecursiveMaximumElementSolution sol = new RecursiveMaximumElementSolution();

        int max = sol.maxElement(ar, ar.length);
        System.out.println("max : " + max);
        System.out.println("step count : " + sol.count);
    }
}