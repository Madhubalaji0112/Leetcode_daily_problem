class Solution {
    public int lengthOfLongestSubstring(String s) {
        int len = 0;
        int maxlen = 0;
        StringBuilder sb = new StringBuilder("");
        for(int i =0;i<s.length() ;i++){
            if(sb.indexOf(String.valueOf(s.charAt(i))) == -1){
                sb.append(String.valueOf(s.charAt(i)));
                len++;
                maxlen = Math.max(len,maxlen);
            }else{
                for(int j=0;j<sb.length();j++){
                    if(sb.charAt(j) == s.charAt(i)){
                        sb.delete(0,j+1);
                        break;
                    }
                }
                sb.append(String.valueOf(s.charAt(i)));
                len = sb.length();
                maxlen = Math.max(len,maxlen);
            }
        }
        return maxlen;
    }
}