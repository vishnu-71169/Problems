/**
 * Problem Link : https://leetcode.com/problems/check-if-string-is-a-prefix-of-array/
 * Platform     : LeetCode
 * Difficulty   : Easy
 */

class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int len = s.length();
        StringBuilder sb = new StringBuilder();
        for(String st: words){
            sb.append(st);
            if(sb.length() == s.length()) return sb.toString().equals(s);
            else if(sb.length() > s.length()) break;
        }
        return false;
    }
}
