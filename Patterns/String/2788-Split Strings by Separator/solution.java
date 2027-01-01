class Solution {
    public List<String> splitWordsBySeparator(List<String> words, char separator) {
        List<String> list = new ArrayList<>();
        for(String word: words){
            int i = 0;
            StringBuilder sb = new StringBuilder();
            while(i < word.length()){
                while(i < word.length() && word.charAt(i) == separator) i++;
                while(i < word.length() && word.charAt(i) != separator) sb.append(word.charAt(i++));
                if(sb.length() != 0) list.add(sb.toString());
                sb.delete(0, sb.length());
            }
        }
        return list;
    }
}