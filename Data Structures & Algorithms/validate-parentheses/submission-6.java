class Solution {
    public boolean isValid(String s) {
        Deque<Character> stk = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (!stk.isEmpty() && matches(c, stk.peek()))
                stk.pop();
            else
                stk.push(c);
        }
        return stk.isEmpty();
    }

    private boolean matches(char c, char top) {
        return (c == ')' && top == '(')
            || (c == ']' && top == '[')
            || (c == '}' && top == '{');
    }
}   