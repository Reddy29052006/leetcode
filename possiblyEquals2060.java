class Solution {
    String s1 = "internationalization";
    String s2 = "i18n";

    public int indexOfFirstDigit(String str) {
        if (str == null)
            return -1;

        for (int i = 0; i < str.length(); i++) {
            if (Character.isDigit(str.charAt(i))) {
                return i;
            }
        }
        return -1;
    }

    

    public boolean possiblyEquals() {
        return true;
    }
}

public class possiblyEquals2060 {
    public static void main(String[] args) {

    }

}
