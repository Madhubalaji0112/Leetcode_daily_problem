class Solution {
    public String reversePrefix(String word, char ch) {
        int e = 0;
        for(int i=0;i<word.length();i++){
            if(word.charAt(i) == ch){
                e = i;
                break;
            }
        }
        StringBuilder sb = new StringBuilder(word.substring(0,e+1));
        sb.reverse();
        sb.append(word.substring(e+1));
        return sb.toString();
    }
}