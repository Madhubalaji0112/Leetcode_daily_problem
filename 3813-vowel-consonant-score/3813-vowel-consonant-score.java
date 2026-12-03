class Solution {
    public int vowelConsonantScore(String s) {
        double v = 0;
        double c = 0;
        for(int i=0;i<s.length();i++){
            if(String.valueOf(s.charAt(i)).matches("[aeiou]")){
                v++;
            }else if(String.valueOf(s.charAt(i)).matches("[a-z]")){
                c++;
            }
           
        }
        if(c>0){
            return (int)Math.floor(v/c);
        }
        return 0;
    }
}