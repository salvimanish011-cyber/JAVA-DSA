class Solution {
    public String longestCommonPrefix(String[] strs) {

        if (strs.length == 0) {
            return "";
        }

        String prefix = "";

        for (int i = 0; i < strs[0].length(); i++) {

            boolean mismatch = false;

            for (int j = 1; j < strs.length; j++) {

                if (i >= strs[j].length() ||
                    strs[j].charAt(i) != strs[0].charAt(i)) {

                    mismatch = true;
                    break;
                }
            }

            if (mismatch) {
                break;
            }

            prefix = prefix + strs[0].charAt(i);
        }

        return prefix;
    }
}