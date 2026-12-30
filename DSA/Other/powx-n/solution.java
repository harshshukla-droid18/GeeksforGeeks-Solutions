
class Solution {
    double power(double b, int e) {
        long exponent = e;

        if (exponent < 0) {
            b = 1.0 / b;
            exponent = -exponent;
        }

        double result = 1.0;

        while (exponent > 0) {
            if (exponent % 2 == 1) {
                result *= b;
            }

            b *= b;
            exponent /= 2;
        }

        return result;
    }
}
