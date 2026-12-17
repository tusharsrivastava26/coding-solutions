/*
 * Problem: Armstrong Number
 * Time Complexity: O(d^2) with the inner loop, where d is the number of digits.
 *                  Since an int has at most 10 digits (and a long has at most 19),
 *                  this runs very fast in practice.
 * Space Complexity: O(1)
 *
 * Key Takeaways:
 * 1. Digit count without a loop: (int) Math.log10(n) + 1
 * 2. Edge cases:
 *    - n < 0 -> false (negative numbers cannot be Armstrong numbers; Math.log10 gives NaN)
 *    - n == 0 -> true (Math.log10(0) gives -Infinity, so handle it first)
 * 3. Avoid Math.pow():
 *    - Uses floating-point (double) math, which is heavier than integer multiplication.
 *    - For larger types like long (>15-17 digits), double loses precision and rounds,
 *      which can produce wrong answers. Pure integer multiplication stays exact.
 * 4. Fun fact: In base 10, there are only 88 Armstrong numbers (largest has 39 digits).
 */

class Solution {
    public boolean armstrongNumber(int n) {
        // Guard against invalid inputs for Math.log10()
        if (n < 0) return false;
        if (n == 0) return true;

        int sum = 0;
        int digits = (int) Math.log10(n) + 1;
        int temp = n;

        while (temp > 0) {
            int digit = temp % 10;

            // Pure integer power calculation instead of Math.pow()
            int power = 1;
            for (int i = 0; i < digits; i++) {
                power *= digit;
            }

            sum += power;
            temp /= 10;
        }

        return sum == n;
    }
}