import java.util.*;

class appealSumSolution {

    public long appealSum(String s) {
        char str[] = s.toCharArray();
        HashMap<Character, Integer> map = new HashMap<>();
        long totalCount = 0;
        long length = str.length;

        for (int i = 0; i < length; i++) {

            if (map.containsKey(str[i])) {
                int index = map.get(str[i]);
                totalCount += (i - index) * (length - i);
            } else {
                totalCount += (i + 1) * (length - 1);
            }

        }
        return totalCount;
    }

}

public class appealSum2262 {
    public static void main(String[] args) {

    }
}
