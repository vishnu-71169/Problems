class Solution {
    public ArrayList<ArrayList<Integer>> fourSum(int[] arr, int target) {
        // code here
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        Arrays.sort(arr);
        for(int i = 0; i < arr.length - 3; i++){
            if(i > 0 && arr[i] == arr[i - 1]) continue;
            for(int j = i + 1; j < arr.length - 2; j++){
                if(j > i + 1 && arr[j] == arr[j - 1]) continue;
                int k = j + 1;
                int l = arr.length - 1;
                while(k < l){
                    int sum = arr[i] + arr[j] + arr[k] + arr[l];
                    if(sum == target){
                        ArrayList<Integer> x = new ArrayList<>();
                        x.add(arr[i]);
                        x.add(arr[j]);
                        x.add(arr[k]);
                        x.add(arr[l]);
                        list.add(x);
                        k++;l--;
                        while(k < l && arr[k] == arr[k - 1]) k++;
                        while(k < l && arr[l] == arr[l + 1]) l--;
                    }
                    else if(sum < target) k++;
                    else l--;
                }
            }
        }
        return list;
    }
}