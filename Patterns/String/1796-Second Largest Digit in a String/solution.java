class Solution {
    public int secondHighest(String s) {
        int lar = -1;
        int sec = -1;
        for(char c: s.toCharArray()){
            if(Character.isDigit(c)){
                int num = (c - '0');
                if(lar < num){
                    sec = lar;
                    lar = num;
                }
                else if(lar > num && sec < num) sec = num; 
            }
        }
        return sec;
    }
}