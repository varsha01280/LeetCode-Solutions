int divide(int dividend, int divisor) {
    if (dividend == INT_MIN && divisor == -1)
        return INT_MAX;

    // Determine sign of result
    int sign = ((dividend < 0) ^ (divisor < 0)) ? -1 : 1;

    // Convert both to long long and positive
    long long a = llabs((long long)dividend);
    long long b = llabs((long long)divisor);

    long long result = 0;

    // Subtract divisor multiples using bit shifting
    while (a >= b) {
        long long temp = b;
        long long multiple = 1;

        while ((temp << 1) <= a) {
            temp <<= 1;
            multiple <<= 1;
        }

        a -= temp;
        result += multiple;
    }

    // Apply sign
    result = (sign == 1) ? result : -result;

    // Ensure result fits in 32-bit integer
    if (result > INT_MAX) return INT_MAX;
    if (result < INT_MIN) return INT_MIN;

    return (int)result;
}
