package leetcode;

public class string_prefix {

    public String longestCommonPrefix(String[] strs) {

        if (strs == null || strs.length == 0) {
            return "";
        }

        for (int i = 0; i < strs[0].length(); i++) {

            for (int j = 1; j < strs.length; j++) {

                if (i >= strs[j].length() ||
                    strs[0].charAt(i) != strs[j].charAt(i)) {

                    return strs[0].substring(0, i);
                }
            }
        }

        return strs[0];
    }

    public static void main(String[] args) {

        string_prefix s1 = new string_prefix();

        String[] sample = {"flower", "floor", "flight"};

        System.out.println(s1.longestCommonPrefix(sample));
    }
}
