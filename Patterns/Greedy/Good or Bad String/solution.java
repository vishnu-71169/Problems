class Solution {
    boolean isGoodOrBad(String s) {
        // code here
        int vowel = 0;
        int consonant = 0;

        for (int i = 0; i < s.length(); i++){
        char ch = s.charAt(i);

        if (ch == '?') {                       
            vowel++;
            consonant++;

        } else if (isVowel(ch)) {
            vowel++;
            consonant = 0;

        } else {
            consonant++;
            vowel = 0;
        }
        if (vowel > 5 || consonant > 3) {
            return false;
        }
        }
        return true;
    }
    boolean isVowel(char ch) {
        return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';// code here
    }
}