class Solution {
    public int maxProfit(int[] prices) {
        // Code here
        int max = 0;
        int temp = 0;
        int low = Integer.MAX_VALUE;
        for(int price: prices){
            temp = price - low;
            low = Math.min(low, price);
            max = Math.max(max, temp);
        }
        return max;
    }
}