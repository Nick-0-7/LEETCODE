
class Solution {
    public String decodeString(String s) {
        Stack<Integer> numstack = new Stack<>();
        Stack<String> mainstack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if (ch >= '0' && ch <= '9') {
                int num = 0;

                while (i < s.length() &&
                       s.charAt(i) >= '0' &&
                       s.charAt(i) <= '9') {
                    num = num * 10 + (s.charAt(i) - '0');
                    i++;
                }

                numstack.push(num);
                i--;
            }
            else if (ch != ']') {
                mainstack.push(String.valueOf(ch));
            }
            else {
                String str = "";

                while (!mainstack.peek().equals("[")) {
                    str = mainstack.pop() + str;
                }

                mainstack.pop();

                int repeat = numstack.pop();
                StringBuilder sb = new StringBuilder();

                while (repeat > 0) {
                    sb.append(str);
                    repeat--;
                }

                mainstack.push(sb.toString());
            }
        }

        StringBuilder ans = new StringBuilder();

        while (!mainstack.isEmpty()) {
            ans.insert(0, mainstack.pop());
        }

        return ans.toString();
    }
}
