class Solution {
    public int evalRPN(String[] tokens) {
        Deque <Integer> stack = new ArrayDeque<>();

        for(String c:tokens)
        {   
            int result = Integer.MIN_VALUE ;
            int temp = Integer.MIN_VALUE ;
            switch(c)
            {
                case "+": result = stack.pop() + stack.pop();
                stack.push(Integer.parseInt(String.valueOf(result)));
                break;
                case "-": temp = stack.pop(); 
                result = stack.pop() - temp;
                stack.push(Integer.parseInt(String.valueOf(result)));
                break;
                case "*": result = stack.pop() * stack.pop();
                stack.push(Integer.parseInt(String.valueOf(result)));
                break;
                case "/": temp = stack.pop();
                result = stack.pop() / temp;
                stack.push(Integer.parseInt(String.valueOf(result)));
                break;
                default:stack.push(Integer.parseInt(String.valueOf(c)));
            }
        }
        return stack.pop();
    }
}
