class Solution {
    public String reverseStr(String s, int k) {
        StringBuilder res = new StringBuilder(s.length());
        for(int i=0;i<s.length();i += 2*k){
            int revend = Math.min(i+k,s.length());
            int blockend = Math.min(i+2*k,s.length());
            StringBuilder sb = new StringBuilder(s.substring(i,revend));
            sb.reverse();
            sb.append(s.substring(revend,blockend));
            res.append(sb);
        }
        return res.toString();
    }
}