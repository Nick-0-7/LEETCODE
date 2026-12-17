class Solution {
    public String firstPalindrome(String[] words) {
        for (String s : words) {
            int start = 0;
            int end = s.length() - 1;
            boolean isPal = true;

            while (start < end) {
                if (s.charAt(start) != s.charAt(end)) {
                    isPal = false;
                    break;
                }
                start++;
                end--;
            }
            if (isPal)
                return s;
        }

        return "";
    }
}
