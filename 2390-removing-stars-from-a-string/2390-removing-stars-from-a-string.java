// class Solution {
//     public String removeStars(String s) {
//         StringBuilder sb = new StringBuilder(s);
//         for(int i=0;i<sb.length();i++){
//             if(sb.charAt(i) == '*'){
//                 sb.deleteCharAt(i);
//                 sb.deleteCharAt(i-1);
//                 i=i-2;
//             }
//         }
//         return sb.toString();
//     }
// }

class Solution {
    public String removeStars(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == '*'){
                sb.setLength(sb.length()-1);
            }else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}