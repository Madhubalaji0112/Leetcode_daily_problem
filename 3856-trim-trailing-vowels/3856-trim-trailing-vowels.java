class Solution {
    public String trimTrailingVowels(String s) {
        StringBuilder sb = new StringBuilder(s);
        // for(int i=0;i<s.length();i++){
        //     if(String.valueOf(s.charAt(i)).matches("[aeiou]")){
        //         sb.deleteCharAt(i);
        //     }else{
        //         break;
        //     }
        // }
        for(int i=sb.length()-1;i>=0;i--){
            if(String.valueOf(sb.charAt(i)).matches("[aeiou]")){
                sb.deleteCharAt(i);
            }else{
                break;
            }
        }
        return sb.toString();
    }
}