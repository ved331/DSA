
class Solution {
    public String longestCommonPrefix(String[] strs) {

        if(strs.length == 0) return "";

        String ans = "";

        for(int i = 0; i < strs[0].length(); i++) {

            char ch = strs[0].charAt(i);

            for(int j = 1; j < strs.length; j++) {

                // Check if index is within current string
                if(i >= strs[j].length()) {
                    return ans;
                }

                // Compare characters
                if(ch != strs[j].charAt(i)) {
                    return ans;
                }
            }

            // Add character to answer
            ans += ch;
        }

        return ans;
    }
}
