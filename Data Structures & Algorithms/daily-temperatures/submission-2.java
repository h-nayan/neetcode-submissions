class Solution {
    public int[] dailyTemperatures(int[] temperatures) {

        int[] res = new int[temperatures.length];
        Arrays.fill(res,0);
        Deque<Integer> stk = new ArrayDeque<>();

        for (int i = 0; i < temperatures.length; i++) {

            while (!stk.isEmpty() && temperatures[i] > temperatures[stk.peek()]) {

                int j = stk.pop();
                res[j] = i - j;
            }
            stk.push(i);
        }

        return res;
    }
}
