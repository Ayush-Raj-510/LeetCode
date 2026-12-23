
class Solution {
    public double myPow(double x, int n) {
        // long power = n;
        // double result = 1.0;
        // if (power < 0) {
        //     power = -power;
        //     x = 1.0 / x;
        // }
        // while (power > 0) {
        //     if ((power & 1) == 1) {
        //         result = result * x;
        //     }
        //     x = x * x;
        //     power = power / 2;
        // }
        // return result; // this is correct code
        return Math.pow(x, n);
    }
}
