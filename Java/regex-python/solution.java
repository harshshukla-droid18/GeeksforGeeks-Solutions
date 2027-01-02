class Solution {
    public boolean isValidPassword(String s) {
        boolean lower = false;
        boolean upper = false;
        boolean digit = false;
        boolean special = false;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= 'a' && ch <= 'z') {
                lower = true;
            } 
            else if (ch >= 'A' && ch <= 'Z') {
                upper = true;
            } 
            else if (ch >= '0' && ch <= '9') {
                digit = true;
            } 
            else if (ch == '$' || ch == '#' || ch == '@') {
                special = true;
            }
        }

        return lower && upper && digit && special;
    }
}