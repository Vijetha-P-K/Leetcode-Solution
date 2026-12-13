class Solution {
    public String replaceDigits(String s) {
        char[] chars = s.toCharArray();

        for (int i = 1; i < chars.length; i += 2) {
            char prevChar = chars[i - 1];
            int shiftAmount = chars[i] - '0';
            chars[i] = shift(prevChar, shiftAmount);
        }

        return new String(chars);
    }

    private char shift(char c, int x) {
        return (char) (c + x);
    }
}