/**
 * Problem Link : https://leetcode.com/problems/minimum-amount-of-time-to-fill-cups/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int fillCups(int[] amount) {
        int max = Math.max(amount[0], Math.max(amount[1], amount[2]));
        int sum = amount[0] + amount[1] + amount[2];
        return (sum - max < max)? max:(sum / 2) + (sum % 2);
    }
}


//0cold 1warm 2hot
//  1    4    2
//   0   3    2
//   0   2    1
//   0   1    0
//   0   0    0
// total = 4secs
