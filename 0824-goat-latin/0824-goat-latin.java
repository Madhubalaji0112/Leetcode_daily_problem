class Solution {
    public String toGoatLatin(String sentence) {
        StringBuilder sb =  new StringBuilder();
        String[] sen = sentence.split(" ");
        int i =0;
        for(String s : sen){
            if(i>0) sb.append(" ");
            char ch = Character.toLowerCase(s.charAt(0));
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                sb.append(s);
                sb.append("ma");
            }else{
                char first = s.charAt(0);
                sb.append(s,1,s.length());
                sb.append(first);
                sb.append("ma");
            }
            for(int j=0;j<=i;j++){
                sb.append('a');
            }
            i++;
        }
        return sb.toString();
    }
}