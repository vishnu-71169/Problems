class Solution {
    public ArrayList<Integer> minMaxCandy(int[] prices, int k) {
        // code here
        ArrayList<Integer> list = new ArrayList<>();
        int low = 0;
        int high = 0;
        int i  = 0;
        int j = prices.length - 1;
        Arrays.sort(prices);
        int n = prices.length;
        while(i < prices.length && n > 0){
            if(n > k){
                low += prices[i];
                i++;
                n -= k + 1;
            }
            else{
                low += prices[i];
                break;
            }
        }
        n = prices.length;
        while(j >= 0 && n > 0){
            if(n > k){
                high += prices[j];
                j--;
                n -= k + 1;
            }
            else{
                high += prices[j];
                break;
            }
        }
        list.add(low);
        list.add(high);
        return list;
    }
}
