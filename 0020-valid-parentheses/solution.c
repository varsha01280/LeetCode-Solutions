bool isValid(char* s) {
        int n = strlen(s);
    char stack[n];
    int top = -1;

    for (int i = 0; i < n; i++) {
        char c = s[i];

        // Push opening brackets
        if (c == '(' || c == '{' || c == '[') {
            stack[++top] = c;
        } 
        else {
            // If stack is empty → invalid
            if (top == -1) return false;

            char last = stack[top--];

            // Check correct matching
            if ((c == ')' && last != '(') ||
                (c == '}' && last != '{') ||
                (c == ']' && last != '[')) {
                return false;
            }
        }
    }

    // If stack is empty → valid
    return top == -1;
}
