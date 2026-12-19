class Solution {
    public boolean isValid(String s) {
        Stack<Character> st = new Stack<>();

        for (char ch : s.toCharArray()) {

            if (ch == 'c') {
                if (st.size() < 2)
                    return false;

                if (st.pop() != 'b' || st.pop() != 'a')
                    return false;
            } 
            else {
                st.push(ch);
            }
        }

        return st.isEmpty();
    }
}