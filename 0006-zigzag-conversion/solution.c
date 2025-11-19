char* convert(char* s, int numRows) {
      int len = strlen(s);
    if (numRows == 1 || numRows >= len) {
        return s;
    }

    // Allocate memory for output
    char* result = (char*)malloc(sizeof(char) * (len + 1));
    int idx = 0;

    int cycle = 2 * numRows - 2;

    for (int row = 0; row < numRows; row++) {
        for (int j = row; j < len; j += cycle) {
            result[idx++] = s[j];

            // For middle rows, need to pick the diagonal character
            int diag = j + cycle - 2 * row;
            if (row != 0 && row != numRows - 1 && diag < len) {
                result[idx++] = s[diag];
            }
        }
    }

    result[idx] = '\0';
    return result;  
}
