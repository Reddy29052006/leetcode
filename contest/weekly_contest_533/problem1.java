package contest.weekly_contest_533;

import java.util.*;

class calculateScoreSolution {
    public int calculateScore(String word, String chars, int[] limits) {
        
        HashMap<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < limits.length; i++) {
            map.put(chars.charAt(i), limits[i]);
        }

        int score = 0;
        for (char c : word.toCharArray()) {
            
            if (map.getOrDefault(c, 0) > 0) {
                map.put(c, map.get(c) - 1);
                score++;
            }
        }
        return score;
    }
}

public class problem1 {
    public static void main(String[] args) {

    }
}