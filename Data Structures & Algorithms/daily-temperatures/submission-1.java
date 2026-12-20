class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] result = new int[temperatures.length];
        Deque<Integer> stack = new ArrayDeque<>();

        for(int i = 0; i < temperatures.length; i++){
            while(!stack.isEmpty() && temperatures[stack.peekLast()] < temperatures[i]){
                int j = stack.pollLast();
                result[j] = i - j;
            }
            stack.offerLast(i);
        }
        return result;
    }
}
