class Solution {
    public int canBeTypedWords(String text, String brokenLetters) {
        int count = 0;
        int i = 0;
        int j = 0;
        boolean valid = true;
        HashSet<Character> set = new HashSet<>();
        for(char c: brokenLetters.toCharArray()){
            set.add(c);
        }
        while(j < text.length()){
            while(text.charAt(j) == ' ') j++;
            if(j < text.length() && Character.isLetter(text.charAt(j))){
                i = j;
                while(j < text.length() && Character.isLetter(text.charAt(j))){
                    if(set.contains(text.charAt(j))) valid = false;
                    j++;
                }
                if(valid == true) count++;
                else valid = true;
            }
        }
        return count;
    }
}