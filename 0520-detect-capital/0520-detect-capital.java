// class Solution {
//     public boolean detectCapitalUse(String word) {
//         boolean flag = false;
//         for(int i=0;i<word.length();i++){
//             if((word.charAt(i) - 0 >64) && (word.charAt(i) - 0) < 91){
//                 flag = true;
//             }
//         }
//         if(flag) return true;
//         boolean flag1 = false;
//         for(int i=0;i<word.length();i++){
//             if((word.charAt(i) - 0 >96) && (word.charAt(i) - 0) < 123){
//                 flag1 = true;
//             }
//         }
//         if(flag1) return true;
//         boolean flag2 = false;
//         for(int i=0;i<word.length();i++){
//             if(Character.isUpperCase(word.charAt(0)) && (word.charAt(i) - 0 >96) && (word.charAt(i) - 0) < 123){
//                 flag2 = true;
//             }
//         }
//         if(flag2) return true;
//         return false;
//     }
// }

class Solution {
    public boolean detectCapitalUse(String word) {
        int upperCount = 0;

        for (int i = 0; i < word.length(); i++) {
            if (Character.isUpperCase(word.charAt(i))) {
                upperCount++;
            }
        }

        return upperCount == word.length()
            || upperCount == 0
            || (upperCount == 1 && Character.isUpperCase(word.charAt(0)));
    }
}