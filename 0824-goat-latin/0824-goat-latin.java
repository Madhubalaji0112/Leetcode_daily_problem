class Solution {
    public String toGoatLatin(String sentence) {
        StringBuilder sb =  new StringBuilder();
        String[] sen = sentence.split(" ");
        int i =1;
        for(String s : sen){
            char ch = Character.toLowerCase(s.charAt(0));
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                sb.append(s);
                sb.append("ma");
            }else{
                // StringBuilder con = new StringBuilder(s);
                char first = s.charAt(0);
                // con.deleteCharAt(0);
                sb.append(s.substring(1));
                sb.append(first);
                sb.append("ma");
                // sb.append(con);

            }
            for(int j=0;j<i;j++){
                sb.append("a");
            }
            i++;
            sb.append(" ");
        }
        sb.deleteCharAt(sb.length()-1);
        return sb.toString();
    }
}