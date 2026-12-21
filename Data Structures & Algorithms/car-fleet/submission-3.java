class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        if (position.length == 0) {
            return 0;
        }
        
        Map<Integer, Integer> hmap = new HashMap<>();

        for (int i = 0; i < position.length; i++) {
            hmap.put(position[i], speed[i]);
        }

        List<Integer> list = new ArrayList<>(hmap.keySet());

        list.sort(Comparator.reverseOrder());

        Deque<Double> stk = new ArrayDeque<>();

        for (Integer ele : list) {

            double time = (double)(target - ele)/hmap.get(ele);

            if (stk.isEmpty() || time > stk.peek()) {
                stk.push(time);
            }
        }

        return stk.size();
    }
}