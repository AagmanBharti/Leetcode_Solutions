class Solution {
    public char shift(char ch, char digit) {
        int dig = digit - '0';
        char c = (char)(ch + dig);
        return c;
    }

    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();

        for (int i = 1; i < arr.length; i += 2) {
            if (Character.isDigit(arr[i])) {
                arr[i] = shift(arr[i - 1], arr[i]);
            }
        }

        return new String(arr);
    }
}