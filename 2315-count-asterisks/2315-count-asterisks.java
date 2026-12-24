// class Solution {
//     public int countAsterisks(String s) {
//         int p = 0;
//         int res =0;
//         for(int i=0;i<s.length();i++){
//             if(s.charAt(i) == '|' && p == 0){
//                 p++;
//             }else if(s.charAt(i) == '|' && p == 1){
//                 p--;
//             }
//             else if( p == 0 && s.charAt(i) == '*'){
//                 res++;
//             }
//         }
//         return res;
//     }
// }