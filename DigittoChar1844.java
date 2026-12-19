class ReplaceDigitsSolution {
    public String replaceDigits(String s) {
        StringBuffer st = new StringBuffer(s);
        for (int i = 1; i < st.length(); i += 2) {
            int num = st.charAt(i) - '0';
            char ch = (char) (st.charAt(i - 1) + num);
            st.setCharAt(i, ch);
        }
        return st.toString();

    }
}

public class DigittoChar1844 {
    public static void main(String[] args) {
        ReplaceDigitsSolution sol = new ReplaceDigitsSolution();

        String s = "a1c1e1";
        s = sol.replaceDigits(s);
        System.out.println("s ->" + s);
    }
}
