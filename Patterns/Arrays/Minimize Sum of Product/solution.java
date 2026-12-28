class Solution {
    public int minProductSum(int[] a, int[] b) {
        // code here
        Arrays.sort(a);
        Arrays.sort(b);
        int sum = 0;
        for(int i = 0, j = b.length - 1; i < a.length && j > -1; i++, j--){
            sum += a[i] * b[j];
        }
        return sum;
    }
}