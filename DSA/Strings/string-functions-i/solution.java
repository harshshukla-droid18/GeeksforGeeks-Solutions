class Solution {

    public String trim(String s1) {
        return s1.trim();
    }

    public int exists(String s1, String s2) {
        return s1.indexOf(s2);
    }

    public String titleIt(String s1) {
        StringBuilder result = new StringBuilder();
        boolean newWord = true;

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);

            if (Character.isWhitespace(ch)) {
                newWord = true;
                result.append(ch);
            } else {
                if (newWord) {
                    result.append(Character.toUpperCase(ch));
                    newWord = false;
                } else {
                    result.append(ch);
                }
            }
        }

        return result.toString();
    }

    public String casesSwap(String s1) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < s1.length(); i++) {
            char ch = s1.charAt(i);

            if (Character.isUpperCase(ch)) {
                result.append(Character.toLowerCase(ch));
            } else if (Character.isLowerCase(ch)) {
                result.append(Character.toUpperCase(ch));
            } else {
                result.append(ch);
            }
        }

        return result.toString();
    }
}