class Solution {
    public String reverseVowels(String s) {
        char[] arr = s.toCharArray();
        int l=0;
        int r =s.length() -1;
        while(l<=r){
            char lch = arr[l];
            char rch = arr[r];
            char slch = Character.toLowerCase(lch); char srch = Character.toLowerCase(rch);
            if((slch == 'a' || slch == 'e' || slch =='i' || slch == 'o' || slch == 'u') && (srch == 'a' || srch == 'e' || srch =='i' || srch == 'o' || srch == 'u')){
                char temp = arr[l];
                arr[l] = arr[r];
                arr[r] = temp;
                l++;r--;
            }else if((slch == 'a' || slch == 'e' || slch=='i' || slch == 'o' || slch == 'u')&&((srch != 'a' || srch != 'e' || srch !='i' || srch != 'o' || srch != 'u'))){
                r--;
            }else if((slch != 'a' || slch != 'e' || slch!='i' || slch != 'o' || slch != 'u')&&(srch == 'a' || srch == 'e' || srch =='i' || srch == 'o' || srch == 'u' )){
                l++;
            }else{
                l++; r--;
            }
        }
        return new String(arr);
    }
}