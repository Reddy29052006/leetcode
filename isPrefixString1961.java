class isPrefixStringSolution {
    public boolean isPrefixString(String s, String[] words) {
        
        int i = 0;

        for (int j = 0; j < words.length; j++) {

            if (!s.startsWith(words[j], i))
                return false;

            i += words[j].length();

            if (s.length() == i)
                return true;
        }

        return false;

    }
}

public class isPrefixString1961 {
    public static void main(String[] args) {
        String s = "iloveleetcode";
        String[] words = new String[] { "i", "love", "leetcode", "apples" };

        isPrefixStringSolution sol = new isPrefixStringSolution();
        boolean val = sol.isPrefixString(s, words);
        System.out.println(val);

    }
}
