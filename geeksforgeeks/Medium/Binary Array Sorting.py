class Solution {
    public void binSort(int[] arr) {
        int left = 0;
        int right = arr.length - 1;
        while(left < right){
            if(arr[left] == 0 && arr[right] == 1){
                left++; right--;
            }
            else if(arr[left] == 1){
                while(right > 0 && right > left && arr[right] == 1) right--;
                if(right > left){
                    arr[right] = 1;
                    arr[left] = 0;
                }
            }
            else if(arr[right] == 0){
                while(left < arr.length && right > left && arr[left] == 0) left++;
                if(right > left){
                    arr[right] = 1;
                    arr[left] = 0;
                }
            }
        }
    }
}
