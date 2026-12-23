class Solution {
    public boolean isValid(String s) {

        if (s.length() % 2 != 0) {
            return false;
        }

        Deque <Character> stack = new ArrayDeque<>();
        
        
        for(char c:s.toCharArray())
        {
            switch(c)
            {
                case '(': stack.push(')');
                break;
                case '[': stack.push(']');
                break;
                case '{': stack.push('}');
                break;
                default:
                    // Closing bracket: it must match the top of the stack
                    if (stack.isEmpty() || stack.pop() != c) {
                        return false;
                    } 
            }
        }
         if( stack.isEmpty())
            return true;
         else 
            return false;
    }
}
