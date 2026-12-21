class Solution {
    public int minSwaps(String s) {
        int balance = 0;
        int max = 0;

        for (char c : s.toCharArray()) {
            if (c == '[')
                balance++;
            else
                balance--;

            max = Math.max(max, -balance);
        }

        return (max + 1) / 2;
    }
}