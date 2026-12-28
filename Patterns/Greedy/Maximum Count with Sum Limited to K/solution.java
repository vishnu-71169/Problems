class Solution {
    public int toyCount(int[] arr, int k) {
        // code here
        Arrays.sort(arr);
        int sum = 0;
        int count = 0;
        int i = 0;
        while(i < arr.length){
            if(sum + arr[i] > k) break;
            else sum += arr[i++];
            count++;
        }
        return count;
    }
}