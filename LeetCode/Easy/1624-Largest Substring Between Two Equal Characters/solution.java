class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        char[] alp = new char[26];
        int max = 0;
        boolean flag = false;
        for(char c: s.toCharArray()){
            alp[c - 'a']++;
            if(alp[c - 'a'] > 1) flag = true;
        }
        for(int i = 0; i < s.length(); i++){
            if(alp[s.charAt(i) - 'a']-- > 1){
                int j = s.length() - 1;
                while(j < s.length() && s.charAt(j) != s.charAt(i)){
                    j--;
                }
                max = Math.max(max, j - i - 1);
            }
        }
        return flag == true? max: -1;
    }
}