class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for(String s: arr){
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        int i = 0;
        while(i < arr.length && k > 0){
            if(map.get(arr[i]) == 1){
                if(k == 1) return arr[i];
                else k--;
            }
            i++;
        }
        return "";
    }
}