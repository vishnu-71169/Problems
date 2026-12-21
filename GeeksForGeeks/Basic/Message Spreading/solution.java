class Solution {
    static int minimumMessages(int n) {
        // code here
        return (n - 1) * 2;
    }
}


//      1(1) ----  2(1, 2) ---- 3(3,2,1) ---- 1(1,2,3) ---- 2(1,2,3)  