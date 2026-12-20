class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int[] wait = new int[temperatures.length];
        Stack<Integer> stack = new Stack<>();
        for(int day = 0; day < temperatures.length; day++){
            while(!stack.isEmpty() && temperatures[day] > temperatures[stack.peek()]){
                int waiting = stack.pop();
                wait[waiting] = day - waiting;
            }
            stack.push(day);
        }
        return wait;
    }
}