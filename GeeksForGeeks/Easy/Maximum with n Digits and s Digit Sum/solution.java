class Solution {
    public String findLargest(int n, int s) {
        // code here
        if(s == 0) return n == 1? "0": "-1";
        StringBuilder res = new StringBuilder();
        for(int i = 0; i < n; i++){
            if(s >= 9){
                res.append('9');
                s -= 9;
            }
            else if(s < 9 && s > 0){
                res.append(Integer.toString(s));
                s = 0;
            }else{
                res.append('0');
            }
        }
        return s == 0 && res.length() == n? res.toString(): "-1";
    }
}