class Solution {
    public boolean checkValidString(String s) {
        Stack<Integer> stack = new Stack<>();
        Stack<Integer> starStack = new Stack<>();
        boolean flag = true;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (ch == '(') {
                stack.push(i);
            } 
            else if (ch == '*') {
                starStack.push(i);
            } 
            else {
                if (!stack.isEmpty()) {
                    stack.pop(); 
                } else if (!starStack.isEmpty()) {
                    starStack.pop();
                } else {
                    flag = false; 
                    break; 
                }
            }
        }
        while (!stack.isEmpty() && !starStack.isEmpty()) {
            if (stack.peek() > starStack.peek()) {
                flag = false;
                break;
            }
            stack.pop();
            starStack.pop();
        }
        if (!stack.isEmpty()) {
            flag = false;
        }

        return flag;
    }
}
