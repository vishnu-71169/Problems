/**
 * Problem Link : https://leetcode.com/problems/minimum-amount-of-time-to-fill-cups/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public int fillCups(int[] amount) {
        int time = 0;
        while(amount[0] > 0 && amount[1] > 0 && amount[2] > 0){
            Arrays.sort(amount);
            amount[1]--;
            amount[2]--;
            time++;
        }
        Arrays.sort(amount);
        while(amount[2] > 0 && amount[1] > 0){
            amount[2]--;
            amount[1]--;
            time++;
        }
        Arrays.sort(amount);
        return time + amount[2];
    }
}


//0cold 1warm 2hot
//  1    4    2
//   0   3    2
//   0   2    1
//   0   1    0
//   0   0    0
// total = 4secs
