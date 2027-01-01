class Solution {
    public int mostWordsFound(String[] sentences) {
        int max = Integer.MIN_VALUE;
        for(String sentence: sentences){
            int i = 0;
            int count = 0;
            while(i < sentence.length()){
                while(i < sentence.length() && sentence.charAt(i) == ' ') i++;
                if(i < sentence.length() && sentence.charAt(i) != ' '){
                    count++;
                    while(i < sentence.length() && sentence.charAt(i) != ' ') i++;
                }
            }
            max = Math.max(max, count);
        }
        return max;
    }
}