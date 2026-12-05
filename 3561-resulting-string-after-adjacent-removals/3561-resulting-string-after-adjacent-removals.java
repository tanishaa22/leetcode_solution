
class Solution {
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);

            if (stack.length() > 0) {
                char last = stack.charAt(stack.length() - 1);

                if (Math.abs(last - c) == 1 ||
                    Math.abs(last - c) == 25) {
                    stack.deleteCharAt(stack.length() - 1);
                    continue;
                }
            }

            stack.append(c);
        }

        return stack.toString();
    }
}
